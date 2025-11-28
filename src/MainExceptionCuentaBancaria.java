public class MainExceptionCuentaBancaria {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(100);

        try {
            System.out.println("Retirando 150€");
            cuenta.retirar(150);
        } catch (SaldoInsuficienteException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        try {
            System.out.println("Retirando 50€");
            cuenta.retirar(50);
        } catch (SaldoInsuficienteException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
