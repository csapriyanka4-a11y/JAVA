public class Reftype {
    enum Years {
        FirstYear,
        SecondYear,
        ThirdYear,
        FourthYear
        public class Years{
        public static void main (Stirng[]args){
            System.out.println(FirstYear);
       System.out.println(SecondYear);
        }
    }

    enum State {
        Jharkhand("Capital of Jharkhand is Ranchi"),
        Bihar("Capital of Bihar is Patna"),
        WestBengal("Capital of West Bengal is Kolkata"),
        Odisha("Capital of Odisha is Bhubaneswar");
        public static void main (String[]args){
       System.out.println(Jharkhand); 
       System.out.println(Bihar);
    }

    public static void main(String[] args) {
        // String Datatype
        String address = "Dhanbad Black Diamond City";
        String location = "Jharkhand";
        System.out.println(address);
        System.out.println(location);

        // Array Datatype
        int[] id = {101, 102, 103, 104, 105};
        String[] name = {"Priyanka", "Pawan", "Sitara", "Simran", "Rajan"};
        String[] address1 = {"Dhanbad", "Ranchi", "Jamshedpur", "Bokaro", "Giridih"};
        System.out.println(id[0]);
        System.out.println(name[0]);
        System.out.println(address1[0]);

        // Enumerations
        System.out.println(Years.FirstYear);
        System.out.println(State.Jharkhand);
    }
}