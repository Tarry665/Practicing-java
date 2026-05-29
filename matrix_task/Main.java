package matrix_task;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner vvod = new Scanner(System.in);
        vvod.useLocale(java.util.Locale.US);
        System.out.println("Select an option:\n");;
        System.out.println("1. Start the program");
        System.out.println("2. Exit the program\n");
        System.out.println("Enter your choice:");

        int x = vvod.nextInt();

        switch(x){
            case 1:
                double[][] myMatrix = defineMatrix(vvod);
                decision(myMatrix, vvod);
                break;
            case 2:
                return;
            default:
                System.out.println("Wrong choice!");
                break;
        }
    }

    public static double[][] defineMatrix(Scanner vvod){
        System.out.println("Enter size of your matrix: ");
        int size = vvod.nextInt();
        if (size <= 0){
            System.out.println("The size is wrong!");
            return null;
        }

        double[][] matrix = new double[size][size];
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                System.out.println("Enter an element in " + (i + 1) + " " + (j + 1));
                matrix[i][j] = vvod.nextDouble();
            }
        }

        System.out.println("Your matrix is: ");

        for(int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.print("\n");
        }
        return matrix;
    }

    public static void decision(double[][] myMatrix, Scanner vvod){
        while(true){
            System.out.println("Select an option:\n");;
            System.out.println("1. Add up all the elements");
            System.out.println("2. Multiply all the elements");
            System.out.println("3. Calculate the sum of the elements of the main diagonal");
            System.out.println("4. Calculate the sum of the elements of the side diagonal");
            System.out.println("5. Exit the program\n");
            System.out.println("Enter your choice:");

            int c = vvod.nextInt();

            switch (c){
                case 1:
                    sum(myMatrix);
                    break;
                case 2:
                    multiply(myMatrix);
                    break;
                case 3:
                    sumMainDiagonal(myMatrix);
                    break;
                case 4:
                    sumSideDiagonal(myMatrix);
                    break;
                case 5:
                    return;
            }
        }
    }

    public static void sum(double[][] myMatrix){
        double sum = 0.0;
        for(int i = 0; i < myMatrix.length; i++){
            for(int j = 0; j < myMatrix.length; j++){
                sum += myMatrix[i][j];
            }
        }
        System.out.println("The sum of all the elements is: " + sum);
    }

    public static void multiply(double[][] myMatrix){
        double multiplication = 1.0;
        for(int i = 0; i < myMatrix.length; i++){
            for(int j = 0; j < myMatrix.length; j++){
                multiplication *= myMatrix[i][j];
            }
        }
        System.out.println("The multiplication of all the elements is: " + multiplication);
    }

    public static void sumMainDiagonal(double[][] myMatrix){
        double sumMain = 0.0;
        for(int i = 0; i < myMatrix.length; i++){
            sumMain += myMatrix[i][i];
        }
        System.out.println("The sum of the elements of the main diagonal is: " + sumMain);
    }

    public static void sumSideDiagonal(double[][] myMatrix){
        double sumSide = 0.0;
        for(int i = 0; i < myMatrix.length; i++){
            sumSide += myMatrix[i][myMatrix.length - i - 1];
        }
        System.out.println("The sum of the elements of the side diagonal is: " + sumSide);
    }
}