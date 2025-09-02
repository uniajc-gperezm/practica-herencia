/**
 * La clase App es la clase principal que contiene el punto de entrada (main)
 * del programa.
 * Su propósito es crear instancias de las clases de cuentas (CuentaAhorros y
 * CuentaCorriente)
 * y demostrar su funcionalidad, mostrando en consola cómo se comportan los
 * objetos y cómo
 * interactúan sus métodos.
 */
public class App {
  /**
   * El método main es el punto de inicio de la ejecución de cualquier programa en
   * Java.
   * 
   * @param args Argumentos de línea de comandos (no se usan en este ejemplo).
   */
  public static void main(String[] args) {
    System.out.println("--- Bienvenido al sistema de Cuentas Bancarias ---");
    System.out.println("Este programa demuestra el concepto de Herencia en POO.\n");

    // --- DEMOSTRACIÓN DE CUENTA DE AHORROS ---
    System.out.println("*** INICIANDO PRUEBA CON CUENTA DE AHORROS ***");

    // 1. CREACIÓN DE UNA CUENTA DE AHORROS
    // Se crea un objeto (instancia) de la clase CuentaAhorros.
    // Se le asigna un saldo inicial de 15000 y una tasa de interés anual del 10%
    // (0.1).
    CuentaAhorros cuentaDeAhorro = new CuentaAhorros(15000, 0.10f);
    System.out.println("Se ha creado una nueva cuenta de ahorros.");
    cuentaDeAhorro.imprimir(); // Se muestra el estado inicial.

    // 2. OPERACIONES DE CONSIGNACIÓN Y RETIRO
    System.out.println("\nRealizando una consignación de $5000...");
    cuentaDeAhorro.consignar(5000); // Saldo esperado: 20000
    cuentaDeAhorro.imprimir();

    System.out.println("\nRealizando 4 retiros...");
    cuentaDeAhorro.retirar(1000); // Retiro 1
    cuentaDeAhorro.retirar(1000); // Retiro 2
    cuentaDeAhorro.retirar(1000); // Retiro 3
    cuentaDeAhorro.retirar(1000); // Retiro 4 (límite sin comisión)
    System.out.println("Después de 4 retiros (límite sin comisión):");
    cuentaDeAhorro.imprimir(); // Saldo esperado: 16000

    // 3. PRUEBA DE COMISIÓN POR RETIRO EXTRA
    System.out.println("\nRealizando un 5to retiro (esto generará comisión)...");
    cuentaDeAhorro.retirar(1000); // Retiro 5 (con comisión)
    System.out.println("Después del 5to retiro:");
    cuentaDeAhorro.imprimir(); // Saldo esperado: 15000

    // 4. PRUEBA DEL EXTRACTO MENSUAL
    System.out.println("\nGenerando el extracto mensual...");
    // El extracto mensual debe:
    // 1. Cobrar comisión por retiros extra (1 retiro extra * $1000 = $1000 de
    // comisión).
    // 2. Calcular y sumar los intereses del mes (15000 * (0.10/12)) = 125.
    // Saldo esperado: 15000 - 1000 (comisión) + 125 (interés) = 14125
    cuentaDeAhorro.extractoMensual();
    cuentaDeAhorro.imprimir();

    // 5. PRUEBA DE CUENTA INACTIVA
    System.out.println("\nRetirando dinero hasta que la cuenta quede inactiva (saldo < 10000)...");
    cuentaDeAhorro.retirar(5000); // Saldo: 14125 - 5000 = 9125. La cuenta se inactivará.
    // El método `extractoMensual` y `retirar` actualizan el estado de la cuenta.
    // El último retiro dejó el saldo en 9125, por lo que la cuenta está inactiva.
    cuentaDeAhorro.imprimir();

    System.out.println("\nIntentando consignar en la cuenta inactiva...");
    cuentaDeAhorro.consignar(1000); // Debería mostrar un error.
    System.out.println("Intentando retirar de la cuenta inactiva...");
    cuentaDeAhorro.retirar(1000); // Debería mostrar un error.
    cuentaDeAhorro.imprimir(); // El saldo no debió cambiar.
    System.out.println("*** FIN DE PRUEBA CON CUENTA DE AHORROS ***\n");

    // --- DEMOSTRACIÓN DE CUENTA CORRIENTE ---
    System.out.println("*** INICIANDO PRUEBA CON CUENTA CORRIENTE ***");

  }
}