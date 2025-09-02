/**
 * La clase CuentaAhorros representa una cuenta de ahorros.
 * Es una SUBCLASE o CLASE HIJA de la clase Cuenta.
 * Hereda los atributos y métodos de Cuenta y añade sus propias reglas de negocio.
 */
public class CuentaAhorros extends Cuenta {

  // ATRIBUTOS ESPECÍFICOS DE CUENTA DE AHORROS
  // ----------------------------------------------------------------

  /**
   * Indica si la cuenta de ahorros está activa (true) o inactiva (false).
   * Una cuenta se considera inactiva si su saldo es inferior a un monto mínimo.
   * El modificador 'protected' permite que futuras subclases de CuentaAhorros
   * puedan acceder a este atributo.
   */
  protected boolean activa;

  // Constantes para las reglas de negocio de la cuenta de ahorros.
  // 'private final' significa que son valores fijos y solo accesibles dentro de esta clase.
  private final float MONTO_MINIMO = 10000;
  private final float COSTO_COMISION_MENSUAL_POR_RETIRO_EXTRA = 1000;

  // CONSTRUCTOR
  // ----------------------------------------------------------------

  /**
   * Constructor de la clase CuentaAhorros.
   *
   * @param saldo     El saldo inicial de la cuenta.
   * @param tasaAnual La tasa de interés anual.
   */
  public CuentaAhorros(float saldo, float tasaAnual) {
    // La primera línea en el constructor de una clase hija DEBE ser una llamada
    // al constructor de la superclase (clase padre) usando 'super()'.
    // Aquí, pasamos el saldo y la tasa anual al constructor de Cuenta.
    super(saldo, tasaAnual);

    // Después de inicializar la cuenta, verificamos si está activa
    // según su saldo inicial.
    actualizarEstadoCuenta();
  }

  // MÉTODOS SOBRESCRITOS
  // ----------------------------------------------------------------
  // Estos métodos ya existen en la clase padre (Cuenta), pero aquí les damos
  // un comportamiento específico para la CuentaAhorros.
  // Esto se llama SOBRESCRITURA DE MÉTODOS (Method Overriding), un pilar del Polimorfismo.

  /**
   * Sobrescribe el método consignar de la clase Cuenta.
   * Solo permite consignar si la cuenta está activa.
   *
   * @param cantidad La cantidad a consignar.
   */
  @Override // Anotación opcional pero recomendada para indicar que estamos sobrescribiendo.
  public void consignar(float cantidad) {
    if (activa) {
      // Si la cuenta está activa, llamamos al método consignar original
      // de la clase padre (Cuenta) para realizar la operación.
      // 'super' nos permite acceder a miembros (métodos o atributos) de la superclase.
      super.consignar(cantidad);
    } else {
      System.out.println("Error: No se puede consignar en una cuenta inactiva.");
    }
  }

  /**
   * Sobrescribe el método retirar de la clase Cuenta.
   * Solo permite retirar si la cuenta está activa.
   *
   * @param cantidad La cantidad a retirar.
   */
  @Override
  public void retirar(float cantidad) {
    if (activa) {
      // Si la cuenta está activa, llamamos al método retirar original de la superclase.
      super.retirar(cantidad);
    } else {
      System.out.println("Error: No se puede retirar de una cuenta inactiva.");
    }
  }

  /**
   * Sobrescribe el método extractoMensual de la clase Cuenta.
   * Añade la lógica para cobrar comisiones por retiros excesivos antes de
   * llamar al método original.
   */
  @Override
  public void extractoMensual() {
    // Si el número de retiros del mes es mayor a 4, se cobra una comisión
    // por cada retiro extra.
    if (numeroRetiros > 4) {
      // La comisión mensual se calcula basada en los retiros adicionales.
      comisionMensual += (numeroRetiros - 4) * COSTO_COMISION_MENSUAL_POR_RETIRO_EXTRA;
    }

    // Una vez calculada la comisión específica de la cuenta de ahorros,
    // llamamos al método extractoMensual de la superclase para que haga
    // el resto del trabajo (restar comisión y calcular intereses).
    super.extractoMensual();

    // Después del extracto, es posible que el saldo haya cambiado, por lo que
    // volvemos a verificar si la cuenta debe seguir activa.
    actualizarEstadoCuenta();
  }

  /**
   * Sobrescribe el método imprimir para mostrar la información relevante
   * de la Cuenta de Ahorros.
   */
  @Override
  public void imprimir() {
    System.out.println("--- Resumen de la Cuenta de Ahorros ---");
    System.out.println("Saldo: " + saldo);
    System.out.println("Comisión mensual: " + comisionMensual);
    System.out.println("Número de transacciones realizadas: " + (numeroConsignaciones + numeroRetiros));
    System.out.println("Estado de la cuenta: " + (activa ? "Activa" : "Inactiva"));
    System.out.println("-------------------------------------");
  }

  // MÉTODO PROPIO DE LA CLASE
  // ----------------------------------------------------------------

  /**
   * Verifica si la cuenta debe estar activa o inactiva basado en el saldo.
   * Este es un método propio de CuentaAhorros, no existe en la clase Cuenta.
   */
  public void actualizarEstadoCuenta() {
    // Si el saldo es menor al monto mínimo requerido, la cuenta se inactiva.
    if (saldo < MONTO_MINIMO) {
      activa = false;
    } else {
      // De lo contrario, se activa.
      activa = true;
    }
  }
}
