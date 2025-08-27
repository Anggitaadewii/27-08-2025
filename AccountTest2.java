import java.util.Scanner;

public class AccountTest2 {
     
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=== Banking Ryu ===");
        SavingsAccount2 sa1 =new SavingsAccount2();
        sa1.name = "Ryu";
        sa1.balance = 1000;
        sa1.interestRate = 0.03;// 3% per tahun

        sa1.displayCustomer(0);
        sa1.deposit(500);
        sa1.withdraw(700);
        sa1.calcInterest(); //tambahkan bunga

        System.out.println();

        SavingsAccount2 sa2 = new SavingsAccount2();
        sa2.name = "Zizi";
        sa2.balance = 1000;
        sa2.interestRate = 0.03; // 3% per tahun

        sa2.displayCustomer(0);
        sa2.deposit(500);
        sa2.withdraw(700);
        sa2.calcInterest(); //tambahkan bunnga
                                                                                                                                                                                                                                                        
        System.out.println("Tabungan anda");
        SavingAccount3 e1= new SavingAccount3();
        e1.name = "Rara";
        e1.balance = 10000;


        System.out.println("Nama: "+e1.name);
        System.out.println("Saldo awal: "+e1.balance);
        


    }
    
}
  