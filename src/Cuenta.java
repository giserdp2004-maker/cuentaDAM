/**En esta clase tenemos un objeto Cuenta que nos muestra el saldo de la cuenta disponible en una cuenta
 * 
 * @autor Gisela
 * @version 1.0
 */
public class Cuenta {
	    private String numero;
	    private float saldo;

	    /**
	     * Contructor de la clase cuenta
	     * @param numCta: el numero de la cuenta
	     * @param saldoCta: el saldo de la cuenta
	     */
	    public Cuenta(String numCta, float saldoCta) {
	        this.numero = numCta;
	        this.saldo = saldoCta;
	    }

	    /**
	     * Metodo getter para obtener el numero de la cuenta
	     * @return numero: numero de la cuenta
	     */
	    public String getNumero() {
	        return numero;
	    }

	    /**
	     * Metodo getter para obtener el saldo de la cuenta
	     * @return saldo: el saldo de la cuenta
	     */
	    public float getSaldo() {
	        return saldo;
	    }

	    /**
	     * Metodo para asignar el numero de la cuenta
	     * @param numCta: numero cuenta
	     */
	    public void setNumero(String numCta) {
	        this.numero = numCta;
	    }

	    /**
	     * Método para asignar el saldo de la cuenta
	     * @param saldoCta:saldo de la cuenta
	     */
	    public void setSaldo(float saldoCta) {
	        this.saldo = saldoCta;
	    }

	    /**
	     *  Método para ingresar dinero en la cuenta
	     * @param importe que ingresas en la cuenta
	     */
	    public void ingresarDinero(float importe) {
	        this.saldo += importe;
	    }

	    /**
	     *  Método para extraer dinero de la cuenta
	     * @param importe que extraes de la cuenta
	     */
	    public void extraerDinero(float importe) {
	        this.saldo -= importe;
	    }

	    /**
	     *  Método para mostrar los datos de la cuenta
	     */
	    public void mostrarCuenta() {
	        System.out.println("N° cuenta: " + getNumero());
	        System.out.println("Saldo: " + getSaldo() + " €");
	    }
}


