/**
 * La clase Cuenta representa una cuenta bancaria genérica.
 * Es la SUPERCLASE o CLASE PADRE en nuestra jerarquía de herencia.
 * Contiene los atributos y métodos comunes a cualquier tipo de cuenta.
 *
 * @author g.perezmoreno
 */
public class Cuenta {
  // ATRIBUTOS
  // ----------------------------------------------------------------
  
  /**
   * Saldo actual de la cuenta.
   * El modificador 'protected' permite que este atributo sea accesible
   * directamente por las clases hijas (subclases) como CuentaAhorros y
   * CuentaCorriente, pero no desde fuera del paquete. Esto es clave para la
   * herencia.
   */
  protected float saldo;

  /**
   * Número de consignaciones realizadas en la cuenta.
   * Es 'protected' para ser accesible por las clases hijas.
   */
  protected int numeroConsignaciones = 0;

  /**
   * Número de retiros realizados en la cuenta.
   * Es 'protected' para ser accesible por las clases hijas.
   */
  protected int numeroRetiros = 0;

  /**
   * Tasa de interés anual de la cuenta.
   * Es 'protected' para ser accesible por las clases hijas.
   */
  protected float tasaAnual;

  /**
   * Comisión mensual que se cobra por el manejo de la cuenta.
   * Es 'protected' para ser accesible por las clases hijas.
   */
  protected float comisionMensual = 0;

  // CONSTRUCTOR
  // ----------------------------------------------------------------

  /**
   * Constructor de la clase Cuenta.
   * Inicializa una nueva cuenta con un saldo y una tasa de interés anual.
   *
   * @param saldo     El saldo inicial de la cuenta.
   * @param tasaAnual La tasa de interés anual (ej. 0.1 para 10%).
   */
  public Cuenta(float saldo, float tasaAnual) {
    // 'this' se usa para referirse a los atributos de la instancia actual.
    this.saldo = saldo;
    this.tasaAnual = tasaAnual;
  }

  // MÉTODOS
  // ----------------------------------------------------------------

  /**
   * Consigna (deposita) una cantidad de dinero en la cuenta.
   * Incrementa el saldo y el número de consignaciones.
   *
   * @param cantidad La cantidad a consignar.
   */
  public void consignar(float cantidad) {
    // Se actualiza el saldo sumando la cantidad recibida.
    saldo = saldo + cantidad;
    // Se incrementa el contador de consignaciones.
    numeroConsignaciones = numeroConsignaciones + 1;
  }

  /**
   * Retira una cantidad de dinero de la cuenta.
   * Solo permite el retiro si el saldo resultante no es negativo.
   *
   * @param cantidad La cantidad a retirar.
   */
  public void retirar(float cantidad) {
    float nuevoSaldo = saldo - cantidad;

    // Se valida que el saldo sea suficiente para el retiro.
    if (nuevoSaldo >= 0) {
      saldo = nuevoSaldo;
      numeroRetiros = numeroRetiros + 1;
    } else {
      System.out.println("Error: La cantidad a retirar excede el saldo actual.");
    }
  }

  /**
   * Calcula el interés mensual y lo añade al saldo.
   * Este es un comportamiento común que las clases hijas pueden usar.
   */
  public void calcularInteres() {
    // La tasa anual se convierte a tasa mensual.
    float tasaMensual = tasaAnual / 12;
    // Se calcula el interés del mes.
    float interesMensual = saldo * tasaMensual;
    // Se suma el interés al saldo.
    saldo = saldo + interesMensual;
  };

  /**
   * Realiza las operaciones de fin de mes: cobra la comisión y calcula intereses.
   * Este método será invocado mensualmente.
   */
  public void extractoMensual() {
    // Se resta la comisión mensual del saldo.
    saldo = saldo - comisionMensual;
    // Se calculan y suman los intereses del mes.
    calcularInteres();
  };

  /**
   * Imprime en consola los datos principales de la cuenta.
   * Este método puede ser sobreescrito por las clases hijas para mostrar
   * información adicional.
   */
  public void imprimir() {
    System.out.println("--- Resumen de la Cuenta ---");
    System.out.println("Saldo: " + saldo);
    System.out.println("Número de consignaciones: " + numeroConsignaciones);
    System.out.println("Número de retiros: " + numeroRetiros);
    System.out.println("Tasa anual de interés: " + tasaAnual);
    System.out.println("Comisión mensual: " + comisionMensual);
    System.out.println("--------------------------");
  }
}