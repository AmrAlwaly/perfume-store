
package perfum.store;

import java.util.Scanner;


public class menu implements Interface{
    
    static int arr[]=new int[4];
    static String arr2[]=new String[4];
    static int many;
    static int cache;
    static int total;
    static int rest;
    
    @Override
    public void getprice()
    {
        for(int i=0;i<4;i++)
            System.out.println("the price:"+arr[i]);
    }
    void menu()

    {
        System.out.println("1) Boss");
        System.out.println("1) Dior");
        System.out.println("1) Blue _chanel");
        System.out.println("1) Lacost");
        System.out.println("  ");System.out.println("  ");
    }
    void sell()
    {
        Scanner s=new Scanner (System.in);
        int num;
        arr[0]=1000;
        arr2[0]="Boos";
        System.out.println("1- The name of the perfum is :"+arr2[0]+"The price is "+arr[0]+" $");
        arr[1]=1500;
        arr2[1]="Dior";
        System.out.println("2- The name of the perfum is :"+arr2[1]+"The price is "+arr[1]+" $");
        arr[2]=1300;
        arr2[2]="Blue _chanel";
        System.out.println("3- The name of the perfum is :"+arr2[2]+"The price is "+arr[2]+" $");
        arr[3]=1100;
        arr2[3]="Lacost";
        System.out.println("4- The name of the perfum is :"+arr2[3]+"The price is "+arr[3]+" $");
        System.out.println("What would you like to buy? ");
        num=s.nextInt(); System.out.println("  ");
        System.out.println("You chose "+arr2[num-1]+"Its price is :"+arr[num-1]);
        System.out.println("How many do you want:  ");
        many=s.nextInt(); System.out.println("  ");
        total=many*arr[num-1];
        System.out.println("the total is: "+total);
        System.out.println("How much you will pay:  ");
        cache=s.nextInt();
        rest=total-cache;
        bill b=new bill();
        b.bill(num-1);
    }
    public menu()
    {
        
    }
    public menu(int cache)
    {
        
    }
    public menu(int cache,int rest)
    {
        
    }
        public menu(int cache,int rest,int total)
        {
    }
        public menu(int cache,int rest,int total,int many)
        {
            
        }
        
}
