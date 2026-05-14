public class Myopprogram{

    public static void main(String[] args) {

        int Marks1 = 72;
        int Marks2 = 58;

        // Arithmetic Operators
        System.out.println(" Arithmetic Operators ");
        System.out.println("Addition="+(Marks1 + Marks2));
        System.out.println("Difference = " + (Marks1 - Marks2));
        System.out.println("Product = " + (Marks1 * Marks2));
        System.out.println("Quotient = " + (Marks1 / Marks2));
        System.out.println("Remainder = " + (Marks1 % Marks2));

        // Concatenation Operator
        String firstName = "Priyanka";
        String lastName = "Singh";

        System.out.println(" Concatenation ");
        String fullName = firstName + " " + lastName;
        System.out.println("Full Name : " + fullName);
        
        // Relational Operators
        System.out.println(" Relational Operators ");
        System.out.println("Marks1 > Marks2 : " + (Marks1 > Marks2));
        System.out.println("Marks1 < Marks2 : " + (Marks1 < Marks2));
        System.out.println("Marks1 == Marks2 : " + (Marks1 == Marks2));
        System.out.println("Marks1 != Marks2 : " + (Marks1 != Marks2));

        // Logical Operators
        boolean hasIDCard = true;
        boolean hasLibraryCard = false;

        System.out.println(" Logical Operators");
        System.out.println("Can Enter Library : " + (hasIDCard && hasLibraryCard));
        System.out.println("Has Any Card : " + (hasIDCard || hasLibraryCard));
        System.out.println("Library Card Missing : " + (!hasLibraryCard));

        // Unary Operators
        int attendance = 85;

        System.out.println(" Unary Operators ");
        System.out.println("Current Attendance = " + attendance);
        System.out.println("Post Increment = " + (attendance++));
        System.out.println("Updated Attendance = " + attendance);
        System.out.println("Pre Decrement = " + (--attendance));

        // Assignment Operators
        int bonusMarks = 10;

        System.out.println(" Assignment Operators ");
        bonusMarks += 5;
        System.out.println("After += : " + bonusMarks);

        bonusMarks -= 3;
        System.out.println("After -= : " + bonusMarks);

        // Bitwise Operators
        int a = 5;   // Binary: 0101
        int b = 3;   // Binary: 0011

        System.out.println(" Bitwise Operators ");
        System.out.println("a & b = " + (a & b)); 
        System.out.println("a | b = " + (a | b)); 
        System.out.println("a ^ b = " + (a ^ b)); 
        System.out.println("~a = " + (~a));       
        System.out.println("a << 1 = " + (a << 1)); 
        System.out.println("a >> 1 = " + (a >> 1)); 

        // Ternary Operator
        String result = (Marks1 >= 60 && Marks2 >= 40)
                ? "Student Passed"
                : "Student Failed";

        System.out.println(" Ternary Operator");
        System.out.println(result);

        // Instance of Operator
         String name = "Priyanka";
         System.out.println(name instanceof String);
    }
}