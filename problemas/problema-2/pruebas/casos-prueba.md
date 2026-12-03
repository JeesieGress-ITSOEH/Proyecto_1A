# Casos de Prueba Manuales - Problema 2: Modulo Financiero-Logico

## Criterio de Comparacion y Decimales
* **Precision decimal:** Se comparan los resultados con **2 cifras decimales** (centavos), debido a que los calculos representan montos monetarios.
* **Tolerancia:** Se acepta una diferencia maxima de +/- 0.01 derivada del redondeo estandar en operaciones de punto flotante de Java (`printf %.2f`).

---

## Tabla de Casos de Prueba

| Caso | Entradas | Calculo manual | Esperado | Obtenido | Coincide |
| :---: | :--- | :--- | :--- | :--- | :---: |
| **1** | Precio: $10000.00<br>P: 1, Q: 1 | Impuesto = 10000 * 0.00 = 0.00<br>Total = 10000 + 0 = 10000.00 | Politica: Exencion Total<br>Impuesto: $0.00<br>Total: $10000.00 | Politica: Exencion Total<br>Impuesto: $0.00<br>Total: $10000.00 | Si |
| **2** | Precio: $15000.00<br>P: 1, Q: 0 | Impuesto = 15000 * 0.08 = 1200.00<br>Total = 15000 + 1200 = 16200.00 | Politica: Impuesto Reducido<br>Impuesto: $1200.00<br>Total: $16200.00 | Politica: Impuesto Reducido<br>Impuesto: $1200.00<br>Total: $16200.00 | Si |
| **3** | Precio: $8500.50<br>P: 0, Q: 1 | Impuesto = 8500.50 * 0.08 = 680.04<br>Total = 8500.50 + 680.04 = 9180.54 | Politica: Impuesto Reducido<br>Impuesto: $680.04<br>Total: $9180.54 | Politica: Impuesto Reducido<br>Impuesto: $680.04<br>Total: $9180.54 | Si |
| **4** | Precio: $20000.00<br>P: 0, Q: 0 | Impuesto = 20000 * 0.16 = 3200.00<br>Total = 20000 + 3200 = 23200.00 | Politica: Impuesto General<br>Impuesto: $3200.00<br>Total: $23200.00 | Politica: Impuesto General<br>Impuesto: $3200.00<br>Total: $23200.00 | Si |
| **5** | Precio: $0.01 (Limite inferior)<br>P: 1, Q: 1 | Impuesto = 0.01 * 0.00 = 0.00<br>Total = 0.01 + 0 = 0.01 | Politica: Exencion Total<br>Impuesto: $0.00<br>Total: $0.01 | Politica: Exencion Total<br>Impuesto: $0.00<br>Total: $0.01 | Si |
| **6** | Precio: $1.00<br>P: 0, Q: 0 | Impuesto = 1.00 * 0.16 = 0.16<br>Total = 1.00 + 0.16 = 1.16 | Politica: Impuesto General<br>Impuesto: $0.16<br>Total: $1.16 | Politica: Impuesto General<br>Impuesto: $0.16<br>Total: $1.16 | Si |
| **7** | Precio: $1000000.00 (Cantidad grande)<br>P: 1, Q: 0 | Impuesto = 1000000 * 0.08 = 80000.00<br>Total = 1000000 + 80000 = 1080000.00 | Politica: Impuesto Reducido<br>Impuesto: $80000.00<br>Total: $1080000.00 | Politica: Impuesto Reducido<br>Impuesto: $80000.00<br>Total: $1080000.00 | Si |
| **8** | Precio: $1234.56 (Centavos complejos)<br>P: 0, Q: 0 | Impuesto = 1234.56 * 0.16 = 197.5296 -> 197.53<br>Total = 1234.56 + 197.5296 = 1432.0896 -> 1432.09 | Politica: Impuesto General<br>Impuesto: $197.53<br>Total: $1432.09 | Politica: Impuesto General<br>Impuesto: $197.53<br>Total: $1432.09 | Si |
| **9** | Precio: -500 (Invalido) -> 5000.00<br>P: 1, Q: 1 | Rechazo por numero negativo.<br>Reintento: 5000 * 0.00 = 0.00<br>Total = 5000.00 | Mensaje de error en precio negativo.<br>Calculo final: Total $5000.00 | Muestra "Error: el precio debe ser mayor que cero".<br>Calculo final: Total $5000.00 | Si |
| **10** | Precio: $7500.00<br>P: 2 (Invalido) -> 1<br>Q: 0 | Rechazo por valor fuera de rango.<br>Reintento: Impuesto = 7500 * 0.08 = 600.00<br>Total = 7500 + 600 = 8100.00 | Mensaje de error al ingresar 2.<br>Calculo final: Total $8100.00 | Muestra "Error: solamente se permite 0 o 1".<br>Calculo final: Total $8100.00 | Si |

---

## Registro de Correcciones
* **Estado final de las pruebas:** Se ejecutaron con exito los diez casos. El programa manejo adecuadamente las entradas habituales, los casos limite con decimales y los reintentos ante datos invalidos sin generar excepciones no controladas. Todos los resultados obtenidos coincidieron con el calculo manual esperado a dos decimales.