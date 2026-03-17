public class Main {
    public static void main(String[] args) {
        Cafe mish= new Cafe(" vainilla", "Largo", 1500);
        Cafe mish2= new Cafe(" Capuccino", "Mediano", 1200);
        System.out.println("Boleta ticket 1");
        mish.mostrarTicket();
        System.out.println("--------------------");
        System.out.println("Boleta ticket 2");
        mish2.mostrarTicket();
    }
}
