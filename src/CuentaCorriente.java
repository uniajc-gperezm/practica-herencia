/**
 * La clase CuentaCorriente representa una cuenta bancaria de tipo corriente.
 * Al igual que CuentaAhorros, es una SUBCLASE o CLASE HIJA de Cuenta.
 * Se especializa en manejar sobregiros, una característica que no existe en las otras cuentas.
 */
public class CuentaCorriente extends Cuenta {

  // ATRIBUTO ESPECÍFICO DE CUENTA CORRIENTE
  // ----------------------------------------------------------------

  /**
   * Representa el monto de dinero que el titular de la cuenta ha usado por encima de su saldo.
   * Es un valor que se "debe" al banco.
   * El modificador 'protected' permite que futuras subclases de CuentaCorriente puedan acceder a él.
   */
  protected float sobregiro;

  // CONSTRUCTOR
  // ----------------------------------------------------------------

  /**
   * Constructor de la clase CuentaCorriente.
   *
   * @param saldo     El saldo inicial de la cuenta.
   * @param tasaAnual La tasa de interés anual.
   */
  public CuentaCorriente(float saldo, float tasaAnual) {
    // Se invoca al constructor de la superclase (Cuenta) para inicializar
    // los atributos heredados (saldo, tasaAnual, etc.).
    super(saldo, tasaAnual);
    // Se inicializa el sobregiro en 0, ya que al crear la cuenta no hay deuda.
    this.sobregiro = 0;
  }

  // MÉTODOS SOBRESCRITOS
  // ----------------------------------------------------------------
  // Aquí se redefine el comportamiento de los métodos heredados para adaptarlos
  // a la lógica de una cuenta corriente con sobregiro.

  /**
   * Sobrescribe el método retirar de la clase Cuenta.
   * Permite retirar dinero incluso si el saldo es insuficiente, generando un sobregiro.
   *
   * @param cantidad La cantidad a retirar.
   */
  @Override
  public void retirar(float cantidad) {
    // Se calcula cuál sería el saldo si se completara el retiro.
    float saldoTemporal = saldo - cantidad;

    // Si el saldo temporal es negativo, significa que el retiro excede el saldo actual.
    if (saldoTemporal < 0) {
      // El monto del sobregiro se incrementa con la cantidad que faltaba.
      // saldoTemporal es negativo, así que restarlo es como sumar su valor absoluto.
      sobregiro = sobregiro - saldoTemporal;
      // El saldo de la cuenta se establece en 0, ya que todo el dinero se ha retirado.
      saldo = 0;
      // Se incrementa el contador de retiros heredado de la clase Cuenta.
      numeroRetiros = numeroRetiros + 1;
    } else {
      // Si el saldo es suficiente, se procede como un retiro normal.
      // Se utiliza el método retirar de la superclase para no duplicar código.
      super.retirar(cantidad);
    }
  }

  /**
   * Sobrescribe el método consignar de la clase Cuenta.
   * Si existe un sobregiro, la consignación se usa primero para pagar esa deuda.
   * El excedente, si lo hay, se abona al saldo.
   *
   * @param cantidad La cantidad a consignar.
   */
  @Override
  public void consignar(float cantidad) {
    // Se verifica si hay una deuda de sobregiro pendiente.
    if (sobregiro > 0) {
      // Se calcula cuánto quedaría del sobregiro después de abonar la cantidad consignada.
      float abonoASobregiro = Math.min(cantidad, sobregiro);
      
      sobregiro -= abonoASobregiro;
      float restante = cantidad - abonoASobregiro;

      // Si aún queda dinero después de pagar el sobregiro, se consigna al saldo.
      if (restante > 0) {
        super.consignar(restante); // Llama al consignar de la clase Cuenta
      } else {
        // Si no sobró dinero, solo se actualiza el número de consignaciones.
        numeroConsignaciones = numeroConsignaciones + 1;
      }

    } else {
      // Si no hay sobregiro, se realiza una consignación normal usando el método de la superclase.
      super.consignar(cantidad);
    }
  }

  /**
   * Sobrescribe el método extractoMensual.
   * En una cuenta corriente estándar, no hay cobros adicionales en el extracto mensual
   * más allá de los que ya maneja la clase base (comisión y cálculo de intereses).
   * Por lo tanto, simplemente llamamos al método de la superclase.
   */
  @Override
  public void extractoMensual() {
    super.extractoMensual();
  }

  /**
   * Sobrescribe el método imprimir para mostrar la información completa,
   * incluyendo el estado del sobregiro.
   */
  @Override
  public void imprimir() {
    System.out.println("--- Resumen de la Cuenta Corriente ---");
    // Llama al método imprimir de la superclase para mostrar los datos comunes.
    super.imprimir();
    // Y luego añade la información específica de esta clase.
    System.out.println("Valor de sobregiro: " + sobregiro);
    System.out.println("-------------------------------------");
  }
}
