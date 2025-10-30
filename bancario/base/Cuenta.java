package taller3.bancario.base;

public class Cuenta {
    private String numero;
    private String tipo;
    private double saldo;
    private cliente titular;

    public Cuenta(String numero, double saldoInicial, String tipo, Cliente titular) {
        this.numero = numero;
        this.tipo = tipo;
        this.titular = titular;
        this.saldo = saldoInicial;

    public Cuenta(String numero, String tipo, cliente titular) {
         this(numero, 0.0, tipo, titular);
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNumero() {
        return numero;
    }

    public cliente getTitular() {
        return titular;
    }

    public boolean retirar(double cantidad) {
        if (cantidad <= 0 || cantidad > saldo) {
              return false;
         } else {
            saldo -= cantidad;
            System.out.println("Retiro exitoso. Saldo actual: " + saldo);
            return true;
        }
    }
}
