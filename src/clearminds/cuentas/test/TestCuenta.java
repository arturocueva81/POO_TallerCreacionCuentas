package clearminds.cuentas.test;

import clearminds.cuentas.Cuenta;

public class TestCuenta {
    public static void main(String[] args) {
    	//1. Creacion de instancias con diferentes contructores
        Cuenta cuenta1 = new Cuenta("03476");
        cuenta1.setSaldo(675);

        Cuenta cuenta2 = new Cuenta("03476","C",98);

        Cuenta cuenta3 = new Cuenta("03476");
        cuenta3.setTipo("C");
        
        //2. Visualizacion inicial
        System.out.println("-------- Valores Iniciales ---------\n");
        cuenta1.imprimir();
        cuenta2.imprimir();
        cuenta3.imprimir();

        System.out.println("\n=== CON MI ESTILO ===");
        cuenta1.imprimirConMiEstilo();
        cuenta2.imprimirConMiEstilo();
        cuenta3.imprimirConMiEstilo();
        
        //modificar saldos y tipos para verificar encapsulamiento
        System.out.println("\n-------- Valores Modificados ---------\n");
        cuenta1.setSaldo(1200.0);
        cuenta1.setTipo("B");

        cuenta2.setSaldo(500.0);
        cuenta2.setTipo("A");

        cuenta3.setSaldo(3500.0);
        //cuenta3.setId("99999"); ESTO NO ES POSIBLE, id solo tiene getter

        cuenta1.imprimir();
        cuenta2.imprimir();
        cuenta3.imprimir();
        
        //3. cuentas adicionales con constructores sobrecargados ---
        System.out.println("\n-------- Cuentas Adicionales ---------\n");

        //constructor 1 — solo ID
        Cuenta cuenta4 = new Cuenta("C004");
        cuenta4.setSaldo(800.0);

        //constructor 2 — completo
        Cuenta cuenta5 = new Cuenta("C005", "B", 3200.0);

        //constructor 2 — completo
        Cuenta cuenta6 = new Cuenta("C006", "C", 7500.0);

        cuenta4.imprimir();
        cuenta5.imprimir();
        cuenta6.imprimir();

        System.out.println("\n=== CUENTAS ADICIONALES CON MI ESTILO ===");
        cuenta4.imprimirConMiEstilo();
        cuenta5.imprimirConMiEstilo();
        cuenta6.imprimirConMiEstilo();

    }
}
