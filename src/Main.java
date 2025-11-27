//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ///Class Product///
        Product mouse = new Product(24468, "computer mouse", 2450, "input device");
        Product keyboard = new Product(23438, "computer keyboard", 4300, "input device");
        Product headphones = new Product(26932, "computer headphones", 3200, "output device");
        Product microphone = new Product(27889, "computer microphone", 1000, "input device");
        Product mouse1 = new Product(24468, "computer mouse", 2450, "input device");
        System.out.println(" ");

        System.out.println(mouse);
        System.out.println(keyboard);
        System.out.println(headphones);
        System.out.println(microphone);
        System.out.println(mouse1);
        System.out.println(" ");

        System.out.println(mouse.equals(keyboard));
        System.out.println(keyboard.equals(headphones));
        System.out.println(microphone.equals(mouse));
        System.out.println(mouse.equals(mouse1));
        System.out.println(" ");

        ///Class Order///
        Product[] basket1 = {mouse, microphone, keyboard};
        Product[] basket2 = {headphones, keyboard};
        Product[] basket3 = {mouse1, headphones, keyboard};
        Product[] basket4 = {mouse, microphone, keyboard};

        Order order1 = new Order("Alex", basket1);
        Order order2 = new Order("Micail", basket2);
        Order order3 = new Order("Max", basket3);
        Order order4 = new Order("Alex", basket4);

        System.out.println("order1.equals(order2) = " + order1.equals(order2));
        System.out.println("order2.equals(order3) = " + order2.equals(order3));
        System.out.println("order3.equals(order4) = " + order3.equals(order4));
        System.out.println("order1.equals(order4) = " + order1.equals(order4));
    }
}