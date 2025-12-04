public class Main {
    public static void main(String[] args) {

        Pessoa p1 = new Pessoa("Eduardo", 22, "12345678900");
        Pessoa p2 = new Pessoa("Eduardo", 22, "12345678900");

        System.out.println(p1.equals(p2)); // true
        System.out.println(p1.hashCode() == p2.hashCode()); // true
    }
}
