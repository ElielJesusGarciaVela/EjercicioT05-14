public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.println("Cálculo de una potencia");
            int base = Integer.parseInt(System.console().readLine("Introduzca la base: "));
            int exponente = Integer.parseInt(System.console().readLine("Introduzca el exponente: "));
            int baseOrig = base;
            int exponenteOrig = exponente;
            while (exponente > 1) {
                base *= baseOrig;
                exponente--;
            }
            if (exponente == 0) {
                base = 1;
            }
            System.out.println(baseOrig + "^" + exponenteOrig + " = " + base);
        } catch (NumberFormatException ex) {
            System.out.println("Introduze un número");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado.");
        }
    }
}
