
package ticketbookingsystem;

import java.util.Scanner;

public class TicketBookingSystem{
 // 1) Constants
    public static final double
       REGULAR_PRICE = 80.0;
    public static final double
       STUDENT_DISCOUNT = 0.20; // 20%
    public static final double
       VIP_SURCHARGE = 30.0;

// 2a) Overloaded method #1: base price by type
public static double calculateTicketPrice(String type){
    if(type == null)return REGULAR_PRICE;
String t = type.trim().equalsIgnoreCase("VIP")? "VIP" : "Regular";
if(t.equals("VIP")){
    return REGULAR_PRICE + VIP_SURCHARGE;
}else{
    return REGULAR_PRICE;
}
} 
// 2b) Overloaded method #2: price by type + student status
public static double calculateTicketPrice(String type, boolean isStudent){
    double base = calculateTicketPrice(type);
    if(isStudent){ 
// apply 20% discount on the base price (Regular or VIP)
return base*(1.0 - STUDENT_DISCOUNT);
    }
return base;
}
public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
 // 3) User input
 System.out.print("Enter ticket type (Regular/VIP): ");
 String ticketTypeInput = scanner.nextLine();
 System.out.print("Are you a student? (yes/no): ");
 String studentInput = scanner.nextLine();
 
 // Normalise inputs
 String ticketType = (ticketTypeInput != null &&
         ticketTypeInput.trim().equalsIgnoreCase("VIP"))? "VIP" : "Regular";
 boolean isStudent = studentInput != null &&
         studentInput.trim().equalsIgnoreCase("yes");
 
 // Calculate final price using the overloaded method
 double finalPrice = calculateTicketPrice(ticketType, isStudent);
 
 // Output summary
 System.out.println();
 System.out.print("============== Ticket Summary ===============");
 System.out.println("Ticket Type  :" + ticketType);
 System.out.println("Student   :" + (isStudent ? "Yes" : "No") );
 System.out.printf("Total Price : R%.2f%n", finalPrice);
 
 scanner.close();
}
}
