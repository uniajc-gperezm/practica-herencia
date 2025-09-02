# Ejercicio Práctico de Herencia en Java: Cuentas Bancarias

Este proyecto es un ejercicio educativo diseñado para demostrar y explicar conceptos fundamentales de la Programación Orientada a Objetos (POO) utilizando Java, con un enfoque especial en la **Herencia**.

## Descripción del Proyecto

El programa simula la gestión de diferentes tipos de cuentas bancarias. Se parte de una clase genérica `Cuenta` que contiene los atributos y comportamientos comunes a todas las cuentas (como tener un saldo, poder consignar y retirar dinero). A partir de esta clase base, se crean clases especializadas (`CuentaAhorros` y `CuentaCorriente`) que heredan de `Cuenta` y adaptan o amplían su funcionalidad para representar las reglas de negocio específicas de cada tipo de cuenta.

## Conceptos de POO Demostrados

Este ejercicio es ideal para comprender los siguientes pilares de la POO:

### 1. Herencia

Es el concepto central del proyecto. La herencia permite que una clase (llamada subclase o clase hija) adquiera los atributos y métodos de otra clase (llamada superclase o clase padre).

- **Superclase:** `Cuenta.java` actúa como la clase padre, definiendo las características básicas de cualquier cuenta.
- **Subclases:** `CuentaAhorros.java` y `CuentaCorriente.java` **heredan** de `Cuenta` usando la palabra clave `extends`. Esto significa que automáticamente disponen de los campos `saldo`, `tasaAnual`, etc., y de los métodos `consignar()`, `retirar()`, etc., sin necesidad de reescribirlos (a menos que se necesite especializar).

### 2. Encapsulamiento

El encapsulamiento consiste en ocultar los detalles internos de un objeto y exponer solo lo que es necesario. En este proyecto se observa mediante:

- **Modificadores de Acceso:** Los atributos en `Cuenta.java` están declarados como `protected`. Esto permite que solo las clases hijas (`CuentaAhorros` y `CuentaCorriente`) puedan acceder a ellos directamente, protegiéndolos de manipulaciones indebidas desde otras partes del programa.
- **Constantes Privadas:** En `CuentaAhorros.java`, valores como `MONTO_MINIMO` son `private final`, lo que significa que son detalles internos de la implementación de esa clase, inaccesibles desde fuera.

### 3. Polimorfismo (por Sobrescritura)

El polimorfismo permite que objetos de diferentes clases respondan al mismo mensaje (llamada de método) de maneras distintas. En este ejercicio, se logra a través de la **sobrescritura de métodos** (`Method Overriding`).

- El método `retirar()` de `Cuenta.java` tiene una lógica básica.
- En `CuentaAhorros.java`, se sobrescribe para verificar primero si la cuenta está activa.
- En `CuentaCorriente.java`, se sobrescribe para permitir sobregiros.

Así, aunque desde fuera se llame al mismo método `retirar()`, el comportamiento que se ejecuta depende del tipo de objeto (`CuentaAhorros` o `CuentaCorriente`) que lo reciba.

## Estructura del Código

El código fuente se encuentra en la carpeta `src/` y está organizado de la siguiente manera:

- `src/Cuenta.java`: La **clase padre** o superclase. Define una cuenta bancaria genérica.
- `src/CuentaAhorros.java`: Una **clase hija** que hereda de `Cuenta`. Añade lógica para cuentas activas/inactivas y comisiones por retiros.
- `src/CuentaCorriente.java`: Otra **clase hija** que hereda de `Cuenta`. Implementa la funcionalidad de sobregiro.
- `src/App.java`: La clase principal con el método `main()`. Se encarga de crear objetos de las diferentes cuentas y simular operaciones para demostrar su funcionamiento.

## Cómo Compilar y Ejecutar el Proyecto

Para probar el código, sigue estos pasos desde la terminal o línea de comandos en la raíz del proyecto.

### 1. Compilar el Código

Este comando compila todos los archivos `.java` que están en la carpeta `src` y guarda los archivos `.class` resultantes en la carpeta `bin`. La carpeta `bin` se creará si no existe.

```bash
javac -d bin src/*.java
```

### 2. Ejecutar el Programa

Este comando ejecuta el programa. Le indica a Java que busque las clases compiladas en el directorio `bin` (`-cp bin`) y que inicie la ejecución en la clase `App`.

```bash
java -cp bin App
```

Al ejecutarlo, verás en la consola la traza de todas las operaciones de simulación: creación de cuentas, consignaciones, retiros, cálculo de comisiones e intereses, etc., junto con el estado de cada cuenta en cada paso.