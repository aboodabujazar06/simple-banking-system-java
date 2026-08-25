Package Main ;
Import java.util.Scanner;
Public class simpleBankSystem {

Static Scanner in= new Scanner (System.in);
  
Static String name ;
Static double balance =0;
Static boolean accountCreated= false ;
    
     
	Public static void main(String[] args) {

Char choice;

Do{
        System.out.print(“Main Menu:\n” +”a: Creat an account\n”+”b: deposit\n”+”c: Withdraw\n”+”d: Show balance\n”+”e:exit\n”) ;
                    
Choice = in.next().toLowerCase().charAt(0);
                              
 Switch (choice){
 Case ‘a’  : creatAnAccount(); break;
                                                                                        
 Case ‘b’ : deposit();   break ;                                                                                
Case ‘c’:  withdraw(); break;                                                                                  
 Case ‘d’ : viewBalance(); break ;                                                                               
Case ‘e’  : 
                    System.out.println(“Thank you for using Simple Banking System.”);
                    Break;
                Default:
                    System.out.println(“Invalid choice. Please try again.”);                                               
                                                            
                                                                      
                                                                                          }			}	while (choice !=’e’);		}																													
	

Public static void creatAnAccount() {
    
If (accountCreated){
System.out.println(“Account already existed”);        
Return;}   

System.out.println(“Enter your name”);    
    In.nextLine();
Name = in.nextLine();
Balance =0;
accountCreated = true;

System.out.println(“Welcome “+name+”, account is created successfully”);    
        
                }

Public static void deposit() {
    
If(!accountCreated){
    
System.out.println(“please make an account first”);    
    
    Return;}   
    
System.out.println(“Enter an amount to deposit”);
Double amount = in.nextDouble();

If (amount<=0){
System.out.println(“Invalid amount”);
     }

Else{ balance +=amount ;
System.out.println(“Deposit Successful”);
}
     
            }
            
Public static void withdraw(){         
  If(!accountCreated){
    
System.out.println(“please make an account first”);    
    
    Return;}
    
 System.out.println(“enter an amount to withdraw”);
 Double amount = in.nextDouble();

If(amount<=0 || amount>balance) {
                          
System.out.println(“Invalid or insufficient amount”);

}     else{ balance -=amount ;  
              
System.out.println(“withdrawal successful”);}
                              
  }            

Public static void viewBalance() {

If(!accountCreated){
    
System.out.println(“please make an account first”);    
    
    Return;}
System.out.println(“your current balance is “+ balance);

}
}


