import java.util.Scanner;
class Welcome{
    void choose(){
    	Scanner s=new Scanner(System.in);
    	while(true){
    		System.out.println("1.login");
    		System.out.println("2.exit");
    		System.out.print("enter your choice:");
    		int ch=s.nextInt();
    		switch(ch){
    		          case 1:
    		          System.out.print("enter card number:");
    		          String a=s.next();
    		          System.out.print("enter pin.");
    		          int b=s.nextInt();
    		          System.out.println("login successful.");
    		          hello();
    		          break;
    		          case 2:
    		          System.out.println("thank u for choosing ABC bank.");
    		          return;
    		          default:System.out.println("invalid choice");
    		          }
          }
          }
          void hello(){}
}
class Bank extends Welcome{
	Scanner s=new Scanner(System.in);
	int current_amount=50000;
	void hello(){
	   		while(true){
	   			System.out.println("");
	   			System.out.println("1.check balance");
	   			System.out.println("2.Deposit money");
	   			System.out.println("3.Withdraw money.");
	   			System.out.println("4.change pin");
	   			System.out.println("5.log out");
	   			System.out.print("enter your choice:");
    		int cho=s.nextInt();
    		switch(cho){
    		          case 1:
    		          System.out.print(""+(current_amount));
    		          break;
    		          case 2:
    		          System.out.print("enter amount to deposit:");
    		          int d=s.nextInt();
    		          current_amount=current_amount+d;
    		          System.out.println("your amount is now:"+(current_amount));
    		          break;
    		          case 3:
    		          System.out.print("enter amount to withdraw:");
    		          int e=s.nextInt();
    		          current_amount=current_amount-e;
    		          System.out.println("your amount is now:"+(current_amount));
    		          break;
    		          case 4:
    		          System.out.print("enter new pin:");
    		          int f=s.nextInt();
    		          System.out.println("your current password is:"+(f));
    		          break;
    		          case 5:
    		          System.out.println("u have been logged out.");
    		          return;
    		          default:System.out.println("invalid choice");
    		          }
	   		}
	}
}
class Main {
    public static void main(String[] args){
    	Bank ob=new Bank();
    	ob.choose();
    }
    }
