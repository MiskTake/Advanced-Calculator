# AdvancedCalculator - Calculadora Avanzada en Java

Una calculadora de consola desarrollada en Java que permite realizar operaciones matemáticas básicas y avanzadas. El proyecto aplica el uso de funciones/métodos para separar responsabilidades, validación de datos y control de flujo con menú interactivo.

---

## 🛠️ Tecnologías usadas

- Java 21
- `Scanner` (entrada de datos por consola)
- Funciones / Métodos estáticos
- Control de flujo (`switch`, `do-while`, `if/else`)
- `Math.pow()` y `Math.sqrt()` de la librería estándar de Java

---

## 🚀 Cómo ejecutar el proyecto

**1. Compilar:**
```bash
javac AdvancedCalculator.java
```

**2. Ejecutar:**
```bash
java AdvancedCalculator
```

> Requiere tener Java 21 instalado. Puedes verificarlo con `java --version`.

---

## 🧮 Funcionalidades

| Opción | Operación        | Descripción                                               |
|--------|------------------|-----------------------------------------------------------|
| 1      | Sumar            | Pide dos números enteros y muestra su suma                |
| 2      | Restar           | Pide dos números enteros y muestra la diferencia          |
| 3      | Multiplicar      | Pide dos números enteros y muestra el producto            |
| 4      | Dividir          | Divide dos números. Valida que el divisor no sea cero     |
| 5      | Potencia         | Calcula la base elevada al exponente (ej: 2^3 = 8)        |
| 6      | Raíz cuadrada    | Calcula la raíz de un número. Valida que no sea negativo  |
| 7      | Módulo o residuo | Muestra el residuo de una división (ej: 10 % 3 = 1)       |
| 8      | Salir            | Cierra el programa                                        |

### Validaciones incluidas
- ❌ No permite dividir por cero
- ❌ No permite calcular raíz cuadrada de números negativos
- ❌ No permite módulo con divisor cero
- ⚠️ Informa al usuario cuando la opción del menú es inválida

---

## 📁 Estructura del repositorio

```
advanced-calculator/
│
├── .gitignore
├── README.md
└── AdvancedCalculator.java
```

---

## 🧠 Aprendizajes del equipo

Trabajar con funciones me permitió entender la importancia de separar la lógica en métodos reutilizables, haciendo el código más limpio y fácil de mantener. Aprendimos que el `main` no debe concentrar toda la lógica, sino coordinar las llamadas a funciones.
