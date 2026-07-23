import java.util.Stack;

public class Hola {
    public static void main(String[] args) {
        Stack<String> movimientos = new Stack<>();

        movimientos.push("Primer paso");
        movimientos.push("Segundo paso");
        movimientos.push("Tercer paso");

        System.out.println("Ultimo movimiento: " + movimientos.pop());
    }
}