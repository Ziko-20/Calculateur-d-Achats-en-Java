import java.util.Scanner;

public class Main {
    public static void main(String[] arg){
        Scanner scanner=new Scanner(System.in);

        System.out.print("What would you like to buy ? : ");
        String item= scanner.nextLine();

        System.out.print("What is the price for each ? : ");
        double price = scanner.nextDouble();

        System.out.print("How many would like to buy ? : ");
        int amount = scanner.nextInt();

        double total = price * amount;

        System.out.println("you have bought "+amount+" "+ item+"\n" + "Your total is : "+total);

        scanner.close();

    }
}
