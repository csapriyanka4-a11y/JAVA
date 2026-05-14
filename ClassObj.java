public class ClassObj {
    private String name;

    public ClassObj(String name) {
        this.name = name;
    }

    public void display() {
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        ClassObj obj = new ClassObj("Example");
        obj.display();
    }
}