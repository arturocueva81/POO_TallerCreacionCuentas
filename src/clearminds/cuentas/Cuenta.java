package clearminds.cuentas;

public class Cuenta {
	private String id;
	private String tipo;
	private double saldo;
	
	//constructores
	public Cuenta (String id) {
		this.id=id;
		this.tipo="A";
	}
	
	public Cuenta(String id, String tipo, double saldo) {
		this.id=id;
		this.tipo=tipo;
		this.saldo=saldo;
	}
	
	//getters y Setters
	public String getId() {
		return id;
	}
	
	public String getTipo() {
		return tipo;
	}
	
	public void setTipo(String tipo) {
		this.tipo = tipo;
		
	}
	
	public double getSaldo() {
		return saldo;
	}
	
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	// Método imprimir
    public void imprimir() {
    	System.out.println("************************");
    	System.out.println("       C U E N T A       ");
    	System.out.println("************************");
        System.out.println("Número de Cuenta: " + id);
        System.out.println("Tipo: " + tipo);
        System.out.println("Saldo: $" + saldo);
        System.out.println("************************");
    }

    // Método imprimirConMiEstilo
    public void imprimirConMiEstilo() {
        System.out.println("<------------------------->");
        System.out.println("  ID     : " + id);
        System.out.println("  Tipo   : " + tipo);
        System.out.println("  Saldo  : $" + saldo);
        System.out.println("<------------------------->");
    }
}
