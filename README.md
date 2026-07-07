![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Actividad Formativa 5 – Profundizando en sobrecarga, sobrescritura y polimorfismo

## 👤 Autor del proyecto

* **Nombre completo:** Marcos Alexis Escobar Avila
* **Sección:** 007A
* **Carrera:** Analista Programador Computacional

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la continuación del desarrollo de la aplicación LlanquihueTourApp, realizada en el contexto de la asignatura Desarrollo Orientado a Objetos I.

El objetivo principal es el uso de sobrecarga, sobrescritura y polimorfismo, aplicando estos conceptos sobre una jerarquía de clases previamente diseñada para representar distintos tipos de servicios turísticos de la agencia Llanquihue Tour.

En esta versión, el sistema permite almacenar distintos servicios turísticos en una misma colección genérica de tipo `List<ServicioTuristico>`, recorrerlos dinámicamente y mostrar su información mediante métodos sobrescritos en cada subclase.

---

## 🎯 Objetivo de la actividad

Aplicar los principios de la Programación Orientada a Objetos mediante:

* La reutilización de una superclase común.
* La creación de subclases especializadas.
* La sobrescritura de métodos mediante `@Override`.
* El uso de referencias de tipo `ServicioTuristico` para invocar comportamientos específicos.
* La gestión de objetos mediante colecciones genéricas.
* La preparación del sistema para futuras ampliaciones sin modificar la estructura principal.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 src/
├── main/
│   ├── java/
│   │   └── com/llanquihuetour/tours/
│   │       ├── data/
│   │       │   ├── GestorDatos.java
│   │       │   └── GestorServicios.java
│   │       │
│   │       ├── model/
│   │       │   ├── Tour.java
│   │       │   ├── ServicioTuristico.java
│   │       │   ├── RutaGastronomica.java
│   │       │   ├── PaseoLacustre.java
│   │       │   └── ExcursionCultural.java
│   │       │
│   │       ├── service/
│   │       │   └── TourService.java
│   │       │
│   │       └── ui/
│   │           └── Main.java
│   │
│   └── resources/
│       └── tours.xlsx
```

---

## 🧩 Clases creadas y modificadas

## ServicioTuristico

**Descripción:**

Superclase que representa un servicio turístico genérico. Contiene los atributos comunes que comparten todos los servicios turísticos.

**Atributos:**

* `nombre`
* `duracionHoras`

**Responsabilidad:**

Servir como clase base para las distintas categorías de servicios turísticos. Desde esta clase se define el método `mostrarInformacion()`, que luego puede ser sobrescrito por las subclases para mostrar información específica.

---

## RutaGastronomica

**Hereda de:**

`ServicioTuristico`

**Atributo adicional:**

* `numeroDeParadas`

**Responsabilidad:**

Representar rutas enfocadas en experiencias gastronómicas, indicando la cantidad de paradas contempladas en el recorrido.

**Aplicación de sobrescritura:**

Sobrescribe el método `mostrarInformacion()` para mostrar los datos generales del servicio y el número de paradas de la ruta gastronómica.

---

## PaseoLacustre

**Hereda de:**

`ServicioTuristico`

**Atributo adicional:**

* `tipoEmbarcacion`

**Responsabilidad:**

Representar paseos turísticos realizados en lagos o ríos, indicando el tipo de embarcación utilizada.

**Aplicación de sobrescritura:**

Sobrescribe el método `mostrarInformacion()` para mostrar la información general del servicio y el tipo de embarcación correspondiente.

---

## ExcursionCultural

**Hereda de:**

`ServicioTuristico`

**Atributo adicional:**

* `lugarHistorico`

**Responsabilidad:**

Representar excursiones orientadas a la visita de lugares históricos o patrimoniales.

**Aplicación de sobrescritura:**

Sobrescribe el método `mostrarInformacion()` para mostrar los datos generales del servicio y el lugar histórico asociado.

---

## GestorServicios

**Descripción:**

Clase perteneciente al paquete `data`, encargada de crear servicios turísticos de prueba.

**Responsabilidad:**

Construir y devolver una colección genérica `List<ServicioTuristico>` que contiene objetos de distintas subclases, como `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`.

---

## Main

**Descripción:**

Clase principal de la aplicación ubicada en el paquete `ui`.

**Responsabilidad:**

Obtener la colección de servicios desde `GestorServicios`, recorrerla con un bucle `for-each` y llamar al método `mostrarInformacion()` desde una referencia de tipo `ServicioTuristico`.

---

## 🧠 Conceptos aplicados

### Sobrescritura de métodos

La sobrescritura se aplica cuando las subclases redefinen el método `mostrarInformacion()` heredado desde `ServicioTuristico`.

Esto permite que cada tipo de servicio turístico muestre información distinta, manteniendo una misma estructura de uso desde la clase principal.

---

### Polimorfismo

El polimorfismo se aplica al almacenar objetos de diferentes subclases dentro de una misma colección:

```java
List<ServicioTuristico> servicios = gestor.obtenerServicios();
```

Luego, cada objeto es recorrido como si fuera un `ServicioTuristico`, pero al llamar al método `mostrarInformacion()`, Java ejecuta la versión correspondiente a la subclase real:

```java
for (ServicioTuristico servicio : servicios) {
    servicio.mostrarInformacion();
}
```

---

### Colecciones genéricas

Se utiliza una colección `List<ServicioTuristico>` para almacenar distintos tipos de servicios turísticos en una misma estructura.

Esto permite que el sistema sea más flexible y escalable, ya que en el futuro se pueden agregar nuevas subclases sin cambiar la lógica principal del recorrido.

---

### Sobrecarga

La sobrecarga corresponde a la creación de métodos o constructores con el mismo nombre, pero con diferentes parámetros.

---

## 🛠️ Tecnologías utilizadas

* Java
* Maven
* IntelliJ IDEA
* Programación Orientada a Objetos (POO)
* Herencia
* Sobrecarga
* Sobrescritura
* Polimorfismo
* Colecciones genéricas
* `List`
* `ArrayList`
* Apache POI
* Streams API
* Optional
* Manejo de excepciones
* Lectura de archivos desde `resources`

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clonar el repositorio:

```bash
git clone https://github.com/Marcos17e05/POO-Sumativa2.git
```

2. Abrir el proyecto en IntelliJ IDEA.

3. Esperar que Maven descargue automáticamente las dependencias necesarias.

4. Compilar el proyecto.

5. Ejecutar la clase principal:

```plaintext
src/main/java/com/llanquihuetour/tours/ui/Main.java
```

6. El programa creará instancias de distintos tipos de servicios turísticos, las almacenará en una colección genérica y mostrará su información por consola aplicando polimorfismo.

---

## 💻 Resultado esperado por consola

```plaintext
=== Servicios turísticos disponibles ===

Ruta Gastronómica:
Nombre: Ruta del Salmón
Duración: 4 horas
Número de paradas: 5
--------------------------------
Ruta Gastronómica:
Nombre: Sabores del Sur
Duración: 3 horas
Número de paradas: 4
--------------------------------
Paseo Lacustre:
Nombre: Lago Llanquihue
Duración: 2 horas
Tipo de embarcación: Bote
--------------------------------
Paseo Lacustre:
Nombre: Río Maullín
Duración: 3 horas
Tipo de embarcación: Lancha
--------------------------------
Excursión Cultural:
Nombre: Puerto Varas Histórico
Duración: 5 horas
Lugar histórico: Muelle Frutillar
--------------------------------
Excursión Cultural:
Nombre: Frutillar Patrimonial
Duración: 4 horas
Lugar histórico: Casa Von Bischoffshaussen
--------------------------------
```

---

## 📌 Conclusión


El uso de `List<ServicioTuristico>` permite gestionar distintos tipos de servicios turísticos en una sola colección, mientras que la sobrescritura del método `mostrarInformacion()` permite que cada subclase muestre su propia información. Gracias al polimorfismo, el sistema puede recorrer todos los servicios desde una referencia común y ejecutar el comportamiento correspondiente según el tipo real del objeto.

---

**Repositorio GitHub:** https://github.com/Marcos17e05/POO-Formativa5

**Fecha de entrega:** [06/07/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Desarrollo Orientado a Objetos I
