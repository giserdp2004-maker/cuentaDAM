/**
 * La clase Cuenta representa una cuenta bancaria con un número identificador
 * y un saldo disponible.
 * 
 * Permite consultar y modificar sus atributos, así como realizar operaciones
 * básicas como ingresar y extraer dinero.
 * 
 * @author Gisela
 * @version 1.0
 */
public class Cuenta {
    
    /** Número identificador de la cuenta */
    private String numero;
    
    /** Saldo disponible en la cuenta */
    private float saldo;

    /**
     * Constructor de la clase Cuenta.
     * 
     * @param numCta número de la cuenta
     * @param saldoCta saldo inicial de la cuenta
     */
    public Cuenta(String numCta, float saldoCta) {
        this.numero = numCta;
        this.saldo = saldoCta;
    }

    /**
     * Obtiene el número de la cuenta.
     * 
     * @return número de la cuenta
     */
    public String getNumero() {
        return numero;
    }

    /**
     * Obtiene el saldo actual de la cuenta.
     * 
     * @return saldo disponible
     */
    public float getSaldo() {
        return saldo;
    }

    /**
     * Establece el número de la cuenta.
     * 
     * @param numCta nuevo número de cuenta
     */
    public void setNumero(String numCta) {
        this.numero = numCta;
    }

    /**
     * Establece el saldo de la cuenta.
     * 
     * @param saldoCta nuevo saldo de la cuenta
     */
    public void setSaldo(float saldoCta) {
        this.saldo = saldoCta;
    }

    /**
     * Ingresa una cantidad de dinero en la cuenta.
     * 
     * @param importe cantidad a ingresar
     */
    public void ingresarDinero(float importe) {
        this.saldo += importe;
    }

    /**
     * Extrae una cantidad de dinero de la cuenta.
     * 
     * @param importe cantidad a extraer
     */
    public void extraerDinero(float importe) {
        this.saldo -= importe;
    }

    /**
     * Muestra por consola los datos de la cuenta.
     */
    public void mostrarCuenta() {
        System.out.println("N° cuenta: " + getNumero());
        System.out.println("Saldo: " + getSaldo() + " €");
    }
}