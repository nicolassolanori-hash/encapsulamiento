class CuentaBancaria {
    private double saldo;

    // Constructor que inicializa el saldo en 0
    public CuentaBancaria() {
        this.saldo = 0.0;
    }

    // Método para depositar dinero
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso. Cantidad depositada: $" + cantidad);
        } else {
            System.out.println("Error: La cantidad a depositar debe ser mayor a 0");
        }
    }

    // Método para retirar dinero con validación
    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: La cantidad a retirar debe ser mayor a 0");
        } else if (cantidad > saldo) {
            System.out.println("Error: No se puede retirar más dinero del disponible. Saldo actual: $" + saldo);
        } else {
            saldo -= cantidad;
            System.out.println("Retiro exitoso. Cantidad retirada: $" + cantidad);
        }
    }

    // Método getter para obtener el saldo
    public double getSaldo() {
        return saldo;
    }

    // Método main para probar la clase
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria();

        cuenta.depositar(500);
        cuenta.retirar(200);
        System.out.println("Saldo: $" + cuenta.getSaldo()); // debe imprimir 300

        // Pruebas adicionales para mostrar las validaciones
        System.out.println("\n--- Pruebas adicionales ---");
        cuenta.retirar(400); // Intentar retirar más de lo disponible
        cuenta.depositar(-50); // Intentar depositar cantidad negativa
        cuenta.retirar(-10); // Intentar retirar cantidad negativa
        System.out.println("Saldo final: $" + cuenta.getSaldo());
    }
}