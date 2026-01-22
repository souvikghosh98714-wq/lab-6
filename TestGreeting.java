interface Greeting {
    void sayHello();
}

public class TestGreeting {
    public static void main(String[] args) {

        Greeting g = new Greeting() {
            public void sayHello() {
                System.out.println("Hello! Welcome to Java Inner Classes.");
            }
        };

        g.sayHello();
    }
}
