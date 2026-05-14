public class Operator {
    public static void main (String[]args){
        System.out.println("Arithmetic Operator");
 int a = 50;
 int b = 60;
 System.out.println(a+b);
 System.out.println(a-b);
 System.out.println(a*b);
 System.out.println(a/b);
 System.out.println(a%b);
 int n=p();
 System.out.println(n);
 int m=q();
 System.out.println(m);
 int o=AO();
 System.out.println(o);
 int r=TO();
 System.out.println(r);
    }

 public static int p(){
    System.out.println("Comparison Operator");
    int d=10;
    int e=20;
 System.out.println(d==e);
 System.out.println(d!=e);
 System.out.println(d>e);
 System.out.println(d<e);
 System.out.println(d>=e);
 System.out.println(d<=e);
 return 0;
 }

 public static int q() {
   System.out.println("Logical Operator");
   boolean result=true;
   boolean result1=false;
  System.out.println(result && result1);
  System.out.println(result || result1);
  System.out.println(! result);
  return 0;   
 }
  public static int AO(){
   System.out.println("Assignment Operator");
   int t=94;
   t+=6;
   System.out.println(t);
   t-=6;
   System.out.println(t);
   t*=6;
   System.out.println(t);
   t/=6;
   System.out.println(t);
   t%=6;
   System.out.println(t);
   return 0;
  }

  public static int TO(){
   System.out.println("Ternary Operator");
   int age=20;
   String result=(age>=18)?"Adult" : "Child";
   System.out.println(result);
   return 0;
  }
 public static int RO(){
   System.out.println("Relational Operator");
   int BRO=25;
   int SIS=20;
   System.out.println(BRO>SIS);
   System.out.println(BRO<SIS);
   System.out.println(BRO>=SIS);
   System.out.println(BRO<=SIS);
   System.out.println(BRO==SIS);
   System.out.println(BRO!=SIS);
   return 0;
 }
  public static int UO(){
   System.out.println("Unary Operator");
   int x=50;
   System.out.println(x++);
   System.out.println(++x);
   System.out.println(x--);
   System.out.println(--x);
   return 0;
  }
  public static int BO(){
   System.out.println("Bitwise Operator");
   int p=5;
   int q=3;
   System.out.println(p & q);
   System.out.println(p | q);
   System.out.println(p ^ q);
   System.out.println(~p);
   return 0;
  }
    }



 