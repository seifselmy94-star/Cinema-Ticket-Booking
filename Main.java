import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void fillseats(char[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = 'O';
            }
        }
    }

    public static void Displayseats(char[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void MainMenu() {
        System.out.println("1. Display Seats");
        System.out.println("2. Book Seat");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Show all movies.");
        System.out.println("5. Show number of available and booked seats");
        System.out.println("0. Exit");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] movieNames = {"Superman", "Avatar", "Minecraft", "Inside Out", "F1"};
        char[][] seats = new char[5][6];
        fillseats(seats);
        int choice = -1;

        while (choice != 0) {
            MainMenu();
            System.out.println("inter your choice");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    Displayseats(seats);
                    break;
                case 2: {
                    System.out.println("inter your seat");
                    int seat = scanner.nextInt();
                    int row = seat / 10;
                    int colm = seat % 10;
                    if (row < 1 || row > seats.length || colm < 1 || seats.length < colm) {
                        System.out.println("Invalid Input");
                    } else if (seats[row - 1][colm - 1] == 'X') {
                        System.out.println("seats already Booked");
                    } else {
                        seats[row - 1][colm - 1] = 'X';
                        System.out.println("seats book successfuly");
                    }
                }
                break;
                case 3: {
                    System.out.println("iter your seat");
                    int seat = scanner.nextInt();
                    int row = seat / 10;
                    int colm = seat % 10;
                    if (row < 1 || row > seats.length || colm < 1 || colm > seats.length) {
                        System.out.println("Invalid Input");
                    } else if (seats[row - 1][colm - 1] == 'O') {
                        System.out.println("seat not Booked");
                    } else {
                        seats[row - 1][colm - 1] = 'O';
                        System.out.println("seats already cancelled");
                    }
                }
                break;
                case 4:
                    for (int i = 0; i < movieNames.length; i++) {
                        System.out.println( movieNames[i]);
                    }
                    break;
                case 5:
                    int Booked = 0;
                    int avaliable = 0;
                    for (int i = 0; i < seats.length; i++) {
                        for (int j = 0; j < seats[i].length; j++) {
                            if (seats[i][j] == 'O') {
                                avaliable++;
                            } else {
                                Booked++;
                            }
                        }
                    }
                    System.out.println("avaliable =" + avaliable);
                    System.out.println("Booked ="+Booked);
                    break;
                case 6:
                    System.out.println("Good Bye");
                default:
                    System.out.println("Invalid Choice");

            }

        }


    }
}