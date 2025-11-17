import java.util.*;

class BurgerShop{
	///////////////creating array for data store//////////////////
		public static String [] orderId = {"B0016","B0017","B0018","B0019"};
		public static String [] custPhone = {"0779664959","071620237","0765363995","0786047773"};
		public static String [] custName = {"Ajantha","Prasanna","Chandima","Dasuni"};
		public static int    [] quntyArray = {1,2,3,4};
		public static double [] totalArray = {500.00,1000.00,1500.00,2000.00};
		public static String [] statusOrder = {"PREPARING","DELIVERED","CANCEL","PREPARING"};
		public final static double BURGERPRICE=500;  // global for price increments
	
		//order status
		public static final int PREPARING=0;
		public static final int  DELIVERED=1; 
		public static final int  CANCEL =2;
		
public static int startPage() { 
    Scanner input = new Scanner(System.in);
    System.out.println("+-------------------------------------------------+");
    System.out.println("|" + "                " + "iHungry Burger" + "                   " + "|");
    System.out.println("+-------------------------------------------------+");
    System.out.println();
    System.out.print("[1] Place Order");
    System.out.println("\t \t[2] Search Best Customer");
    System.out.print("[3] Search Order");
    System.out.println("\t[4] Search Customer");
    System.out.print("[5] View Order");
    System.out.println("\t \t[6] Update Order Details");
    System.out.print("[7] Exit");
    System.out.println();
    System.out.println();
    System.out.print("Enter an option to continue -> ");
    int homeOption = input.nextInt();
    return homeOption;  // return the user's input
}	
///////////////////[1]PLACE ORDER CATEGORIES//////////////////////	
	public static void placeOrder(){
		Scanner input = new Scanner(System.in);
		System.out.println("+----------------------------------------------+");
		System.out.println("|"+"                "+"Place Order"+"                   "+"|");
		System.out.println("+----------------------------------------------+");
		System.out.println("\n");
		
	orderDetails:do{	
	//adding phone no,customer name,quantity as inputs//
	//*******phone no**************
	
	String newId = generateId();
	System.out.println("ORDER ID : "+newId);
	System.out.println("===================");
	System.out.println("\n");
	
	
	System.out.print("Enter Customer ID (phone no) : ");
	String enterPhone = input.next();
	
	
		
	if (enterPhone.length() == 10 && enterPhone.startsWith("0")) {
		extendArray();
		int index =search(enterPhone,custPhone);
		
		custPhone[custPhone.length-1]= enterPhone;
		orderId[orderId.length-1]= newId;
		statusOrder[statusOrder.length - 1] = "PREPARING";  // add wedim prepare kiyl waten hadnw
		
		if(index!=-1){
			//System.out.println("Enter Customer ID (phone no) : "+custPhone[index]);
			System.out.println("Enter Customer Name : "+custName[index]);
			 custName[custName.length-1] = custName[index];
			
		}else{
			System.out.print("Enter Customer Name : ");
		    String enterName = input.next();
		   custName[custName.length-1] = enterName;
		} 
		
	
			
	}else{
		System.out.println("Invalid phone number");
	}
	
	//******Quntity**********
	//int validQuanty = 0;
	System.out.print("Enter Burger Quantity : ");
	int enterQuanty = input.nextInt();	
	
	if(enterQuanty > 0){
			//******total*********
		double total= enterQuanty*BURGERPRICE;
		System.out.print("Total Value : "+total);
		System.out.println("\n");
		
		
		totalArray[totalArray.length-1] = total;
		quntyArray[quntyArray.length-1] = enterQuanty;
		
	 }else{
		 System.out.println("Enter valid quantity");
		
	 }

	 System.out.print("Are you confirm order (Y/N) : ");
				char op=input.next().charAt(0);
				if(op=='Y'||op=='y'){
					System.out.println("your order is entered to the system sucessfully");
					break;
				}else if(op=='N'||op=='n'){
	 System.out.print("Do you want to place another order(Y/N)? : ");
                char check=input.next().charAt(0);  
				 if(check=='Y'||check=='y'){
					continue orderDetails;
					
				}else if(check=='N'||check=='n'){
					 startPage();
					 return;
				}
			
		}
	    
 //}while(true);
	
}while(true);
}
	 //genarate id
	public static String generateId(){ 
		String lastId=orderId[orderId.length-1]; // last id ek widit tama add krne me code line eken
		int idNo=Integer.parseInt(lastId.substring(1));
		String newId=String.format("B%04d",idNo+1);
		return newId;	
	}
////array ekt aluten element ekk ektu wedi array ek dig krgn use krnw	
	public static void extendArray(){
			int size = orderId.length;
			String newOrderId[]  = new String[size+1];
			String newCustPhone[]   = new String[size+1];
			String newCustName[] = new String[size+1];
			int  newquntyArray[]    = new int[size+1];
			double newtotalArray[]  = new double[size+1];
			String newstatusOrder[] = new String[size+1];
		
		for(int i =0;i<size;i++){
			newOrderId[i] = orderId[i];
			newCustPhone[i]= custPhone[i];
			newCustName[i] =  custName[i];
			newquntyArray[i] = quntyArray[i];
			newtotalArray[i] = totalArray[i];
			newstatusOrder[i] = statusOrder[i];
		}
			orderId    = newOrderId;
			custPhone  = newCustPhone;
			custName   = newCustName;
			quntyArray = newquntyArray;
			totalArray = newtotalArray;	
			statusOrder = newstatusOrder;
	   }
	   
//////////////[2]BEST CUSTOMER///////////////////////////////////////////////////
	public static void bestCustomer(){
		Scanner input = new Scanner(System.in);
		System.out.println("+--------------------------------------+");
		System.out.println("|"+"            "+"Best Customer"+"             "+"|");
		System.out.println("+--------------------------------------+");
		System.out.println();
		
		do{
		 for(int i=0;i<totalArray.length-1;i++){
			for(int j=0;j<totalArray.length-1;j++){
				if(totalArray[j+1]>totalArray[j]){
					double temp = totalArray[j];
					totalArray[j]=totalArray[j+1];
					totalArray[j+1]=temp;
				}
				
			} 
			 
		 }
						 //////////displaying order details////////
		System.out.println("+-------------------------------------------+");
		System.out.printf("| %-12s  %-12s  %-10s    |\n",  "CustomerID", "Name", "OrderValue");
		System.out.println("+-------------------------------------------+");
		for (int k = 0; k < totalArray.length; k++) {
		System.out.printf("| %-12s  %-12s  %-10s    |\n",custPhone[k], custName[k],  totalArray[k]);
	}
        System.out.println("+-------------------------------------------+");          
		System.out.println("\n");
		
	System.out.print("Do you want to go main menu(Y/N) : ");
					char check = input.next().charAt(0);
					if(check=='Y'||check=='y'){
						 startPage(); 
					}else if(check=='N'||check=='n'){
						break ;
					}	
		}while(true);
		
		
	}
//////////////[3]SEARCH ORDER/////////////////
	public static void searchOrder(){
		Scanner input = new Scanner(System.in);
		System.out.println("+----------------------------------------------------------------------------+");
		System.out.println("|"+"                                    "+"Search Order"+"                            "+"|");
		System.out.println("+----------------------------------------------------------------------------+");
		System.out.println();
		
	checkPhoneId:do{
		System.out.print("Enter Customer Id : ");	
		String phoneId = input.next();
		System.out.println("\n");
		int index = search(phoneId,custPhone);
		if(index !=-1){
			
				 //////////displaying order details////////
		System.out.println("+-----------------------------------------------------------------------------+");
		System.out.printf("| %-10s  %-12s  %-10s  %-8s  %-12s  %-12s   |\n", "OrderID", "CustomerID", "Name", "Quantity", "OrderValue", "OrderStatus");
		System.out.println("+-----------------------------------------------------------------------------+");
		
		System.out.printf("| %-10s  %-12s  %-10s  %-9d  %-12.2f  %-12s |\n",
                  orderId[index], custPhone[index], custName[index], 
                  quntyArray[index], totalArray[index], statusOrder[index]);
        System.out.println("+-----------------------------------------------------------------------------+");          
		System.out.println("\n");
		
		System.out.print("Do you want to search another customer details(Y/N) : ");
					char op=input.next().charAt(0);
					if(op=='Y'||op=='y'){
						continue checkPhoneId; 
					}else if(op=='N'||op=='n'){
						break checkPhoneId;
					}
		}else{
			System.out.print("Invalid order ID.Do you want to enter again(Y/N) ");
					char check=input.next().charAt(0);
			         if(check=='Y'||check=='y'){
						continue checkPhoneId; 
					}else if(check=='N'||check=='n'){
						break checkPhoneId;
					}
		}
		
	  }while(true);
	
}
///////////////////[4]SERCH CUSTOMER DETAILS/////////////////////////////
public static void searchCustDetails(){
	
		Scanner input = new Scanner(System.in);
		System.out.println("+------------------------------------------------------+");
		System.out.println("|"+"            "+"Search Customer Details"+"                       "+"|");
		System.out.println("+------------------------------------------------------ +");
		System.out.println();
	
custDetail:do{	
			System.out.print("Enter Customer Id : ");	
			String phoneId = input.next();
			System.out.println("\n");
			int index = search(phoneId,custPhone);
		if(index !=-1){
			System.out.println("Customer ID -"+custPhone[index]);
			System.out.println("Name        -"+custName[index]);
			System.out.println("\n");
			System.out.println("Customer Order Details");
			System.out.println("========================");
			System.out.println("\n");

								 //////////displaying order details////////
		System.out.println("+-------------------------------------------+");
		System.out.printf("| %-12s  %-12s  %-10s    |\n",  "Order_ID", "Order_Quantity", "Total_Value");
		System.out.println("+-------------------------------------------+");
		
		System.out.printf("| %-12s  %-12s  %-10s    |\n",orderId[index], quntyArray[index],  totalArray[index]);
        System.out.println("+-------------------------------------------+");          
		System.out.println("\n");

			
			
			
		}else{
			System.out.println("\t\t This customer ID is not added yet....");
			System.out.println("\n");
			System.out.print("Do you want to search another customer details() again(Y/N) ");
					char check=input.next().charAt(0);
			         if(check=='Y'||check=='y'){
						continue custDetail; 
					}else if(check=='N'||check=='n'){
						 startPage();
					}
			
		}
		System.out.print("Do you want to search another customer details() again(Y/N) ");
					char check2=input.next().charAt(0);
			         if(check2=='Y'||check2=='y'){
						continue custDetail; 
					}else if(check2=='N'||check2=='n'){
						 startPage();
					}
	
}while(true);
	
}
///////////////////[5]VIEW ORDERS////////////////////////////////////////////
public static void viewOrders(){
	Scanner input = new Scanner(System.in);
		System.out.println("+----------------------------------------------------------------------------+");
		System.out.println("|"+"                                    "+"View Order List"+"                        "+"|");
		System.out.println("+----------------------------------------------------------------------------+");
		System.out.println("\n");	
		
	slectcOrder:do{
				System.out.println("\t[1] Deliverd Order");
				System.out.println("\t[2] Preparing Order");
				System.out.println("\t[3] Cancel Order");
				System.out.println("\n");
				System.out.print("Enter an option to continue > : ");
				int option=input.nextInt();	
		
				String status ="";
				if(option==1) {
					status = "DELIVERED";
					System.out.println("+----------------------------------------------------------------------------+");
					System.out.println("|"+"                                    "+"Delivered Order List"+"                                  "+"|");
					System.out.println("+----------------------------------------------------------------------------+");
				    System.out.println("\n");
					
				}else if(option==2){
					status = "PREPARING";
					System.out.println("+----------------------------------------------------------------------------+");
					System.out.println("|"+"                                    "+"Preparing Order List"+"                            "+"|");
					System.out.println("+----------------------------------------------------------------------------+");
				
				}else if((option==3)){
					status = "CANCEL";
					System.out.println("+----------------------------------------------------------------------------+");
					System.out.println("|"+"                                    "+"Cancelling Order List"+"                            "+"|");
					System.out.println("+----------------------------------------------------------------------------+");
				}
		int count = 0;
				System.out.println("+-----------------------------------------------------------------+");
				System.out.printf("| %-10s  %-12s  %-10s  %-8s  %-12s    |\n", 
                "OrderID", "CustomerID", "Name", "Quantity", "OrderValue");
				System.out.println("+-----------------------------------------------------------------+");
				
				
		for (int i = 0; i < statusOrder.length; i++){
			if(statusOrder[i].equalsIgnoreCase(status)){
				System.out.printf("| %-10s  %-12s  %-10s  %-9d  %-12.2f   |\n",orderId[i], custPhone[i], custName[i], quntyArray[i], totalArray[i]);
				System.out.println("+-----------------------------------------------------------------+");          
				  count++;
			}
				
			
		}
		System.out.print("Do you want to go home page(Y/N)? : ");
                char check=input.next().charAt(0);  
				 if(check=='Y'||check=='y'){
					 startPage();
					 return;
					
				}else if(check=='N'||check=='n'){
					break;
				}
				
		}while(true);
		
	}
///////////////////[6]UPDATE ORDERS/////////////////////////////////////////
public static void updateOrders(){
		Scanner input = new Scanner(System.in);
		System.out.println("+----------------------------------------------------------------------+");
		System.out.println("|"+"                               "+"Update Order Details"+"                   "+"|");
		System.out.println("+----------------------------------------------------------------------+");
		System.out.println("\n");
		
	updateDEtails:do{
		System.out.print("Enter Order Id : ");	
		String upOrderId = input.next();
		System.out.println("\n");
		int index = search(upOrderId,orderId);
		String checkState;
		if(index !=-1 && statusOrder[index].equalsIgnoreCase("PREPARING")){
			
				 //////////displaying order details////////
		System.out.println("Order ID    - "+orderId[index]);  
	    System.out.println("Customer ID - "+custPhone[index]);
	    System.out.println("Name        - "+custName[index]);
	    System.out.println("Quantity    - "+quntyArray[index]);
	    System.out.println("OrderValue  - "+totalArray[index]);
	    System.out.println("OrderStatus - "+statusOrder[index]);   
		System.out.println("\n");
		
		do{System.out.println("What do you want to update?");
			System.out.println("\t[1] Quantity");
			System.out.println("\t[2] Status");
			System.out.println("\n");
			System.out.print("Enter your option >");
			int option = input.nextInt();
			
			if(option ==1){
				System.out.println("Quantity Update");
				System.out.println("================");
				System.out.println("\n");
				System.out.println("Order ID    - "+orderId[index]);  
				System.out.println("Customer ID - "+custPhone[index]);
				System.out.println("Name        - "+custName[index]);
				System.out.println("\n");
				System.out.print("Enter your quantity update value :");
				int upQuntity = input.nextInt();
				 if(upQuntity>0){
					 System.out.println("\t\t\tUpdate order quantity succesfully.....");	
					 System.out.println("\n");
					 System.out.println("New order quantity - "+upQuntity);
					quntyArray[index] = upQuntity;
			    double value = upQuntity*BURGERPRICE;
			    System.out.println("New order value -"+value);
			    totalArray[index] = upQuntity * BURGERPRICE;
			    System.out.println("\n");
			     System.out.print("Do you want to update another order details (Y/N)?");
			     char check=input.next().charAt(0);  
				 if(check=='Y'||check=='y'){
					continue updateDEtails;
					 
					
				}else if(check=='N'||check=='n'){
					break updateDEtails;
				}
				 }else{
					 System.out.println("Enter valid Quantity"); 
					 
				 }
				
			}else if(option==2){
				System.out.println("Status Update");
				System.out.println("================");
				System.out.println("\n");
				System.out.println("Order ID    - "+orderId[index]);  
				System.out.println("Customer ID - "+custPhone[index]);
				System.out.println("Name        - "+custName[index]);
				System.out.println("\n");
				System.out.println("\t\t(0)Cancel");
				System.out.println("\t\t(1)preparing");
				System.out.println("\t\t(2)Delivered");
				
				System.out.print("Enter new order status  -");
				int upStatus = input.nextInt();
				System.out.println("\n");
				System.out.println("\t\tUpdate order status successfully...");
				System.out.println("\n");
				System.out.println("new order status -"+upStatus);
				System.out.println("\n");
				System.out.println("Do you want to update another order details (Y/N)?");
			     char check1=input.next().charAt(0);  
				 if(check1=='Y'||check1=='y'){
					continue updateDEtails;	
				}else if(check1=='N'||check1=='n'){
					break updateDEtails;
				}
				 
			}
			
			
		}while(true);
		
	}else{
		System.out.print("This order is alredy"+" "+statusOrder[index]+"..."+"you can not update this order....");
		System.out.println("\n");
		System.out.print("Do you want to update another customer details(Y/N) : ");
		System.out.println("\n");			
					char op=input.next().charAt(0);
					if(op=='Y'||op=='y'){
						continue updateDEtails; 
					}else if(op=='N'||op=='n'){
						break updateDEtails;
					}
		}
	}while(true);
}
/////////////serach method for all details cheking(using all methods to when check)////////////////////////
  	public static int search(String id,String[] array){
		for (int i = 0; i < orderId.length; i++){
			if(id.equalsIgnoreCase(array[i])){
				return i;
			}
		}
		return -1;
	}
////////////////////[7]EXIT///////////////////////////////////////////
public static void exit(){ 
		clearConsole(); 
		System.out.println("\n\t\tYou left the program...\n"); 
		System.exit(0); 
}
public final static void clearConsole() { 
		try { 
			final String os = 
			System.getProperty("os.name"); if 
			(os.contains("Windows")) { 
			new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor(); 
		} else { 
			System.out.print("\033[H\033[2J"); 
			System.out.flush(); 
			} 
		} catch (final Exception e) { 
		e.printStackTrace(); 
		// Handle any exceptions. 
		} 
		} 
//////////////main method ek///////////////////////////////	 
public static void main(String args[]) {
    Scanner input = new Scanner(System.in);
    
    while (true) {  // keep looping to go back to main menu
        int homeOption = startPage();  // get the user's choice

        switch (homeOption) {
            case 1:
                placeOrder(); 
                clearConsole();
                break;
            case 2:
                bestCustomer();
                 clearConsole();
                break;
            case 3:
                searchOrder();
                 clearConsole();
                break;
            case 4:
				searchCustDetails();
				 clearConsole();
               break;
            case 5:
                viewOrders();
                 clearConsole();
                break;
            case 6:
                updateOrders();
                 clearConsole();
                break;
            case 7:
                 exit();
                 clearConsole();
				break;
        }
    }
}
	
}
