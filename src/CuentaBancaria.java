public class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public double getSaldo() {
        return saldo;
    }

    public void retirar(double cantidad) throws SaldoInsuficienteException{
        if (cantidad > saldo) {
            throw new SaldoInsuficienteException("No puedes retirar " + cantidad + "€. Tienes disponible de saldo: " +
                    saldo + "€");
        }

        saldo -= cantidad;
        System.out.println("Dinero retirado exitosamente. Tienes de saldo: " + saldo + "€.");
    }
}
