package pawan;

public class Test4 {
    public void M1() {
        int i = 10;
        System.out.println(i); // Access inside the method
    }

    public static void main(String[] args) {
        Test4 t = new Test4();
        t.M1(); // This will print 10
    }
}
