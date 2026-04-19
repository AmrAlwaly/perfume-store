
package Book.store;


import java.util.Scanner;





public class BookStore {


    public static void main(String[] args) {
        System.out.println("Welcome to the store");
        System.out.println("  ");
        menu m=new menu();
        int num;
        do{
            Scanner s=new Scanner(System.in);
            System.out.println("1- the menu.");
            System.out.println("2- If you want to by");
            System.out.println("0- Exit");
            num=s.nextInt();
            switch(num)
                    {
                case 1: m.menu();
                break;
                case 2: m.sell();
                break;
                case 0:
            }
            
        }while(num!=0);
    }
    
}
