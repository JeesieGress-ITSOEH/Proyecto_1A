# Problema 2: Modulo Financiero-Logico para la Determinacion de Impuestos

## 1. Enunciado y Proposito
El proposito de este programa es automatizar la facturacion y calculo de impuestos en la compra de equipo tecnologico, aplicando reglas de logica proposicional basadas en dos condiciones: si el comprador es estudiante acreditado (Proposicion P) y si el articulo pertenece al catalogo educativo (Proposicion Q). A partir de la combinacion logica de estas condiciones, el sistema determina la politica fiscal correspondiente (Exencion Total, Impuesto Reducido o Impuesto General), calcula el monto exacto del gravamen y muestra el total a pagar detallado.

---

## 2. Entradas y Salidas

### Entradas
* **Precio base del equipo:** Valor numerico decimal mayor a cero.
* **Proposicion P (¿Es estudiante acreditado?):** Valor entero binario (1 para Si, 0 para No).
* **Proposicion Q (¿Pertenece al catalogo educativo?):** Valor entero binario (1 para Si, 0 para No).

### Tipos de datos y valores validos
* **Precio base:** Tipo decimal de doble precision (`double`), estrictamente positivo, finito y menor a `Double.MAX_VALUE / 1.16` para evitar desbordamientos numericos.
* **Respuestas logicas:** Tipo entero (`int`), admitiendo unicamente los valores discretos `0` o `1`.

### Salidas
* **En consola:**
  * Desglose del precio base ingresado.
  * Evaluacion textual de las condiciones P y Q ("Si cumple" o "No cumple").
  * Politica fiscal asignada y su justificacion explicativa.
  * Porcentaje de impuesto aplicado (0%, 8% o 16%).
  * Monto calculado del impuesto en formato de moneda ($).
  * Total final a pagar por el equipo.

---

## 3. Procedimiento de Solucion

### Logica Proposicional y Politicas Fiscales
La determinacion de la tasa de impuesto se rige bajo la siguiente tabla de decisiones:

| Condicion P (Estudiante) | Condicion Q (Catalogo) | Operacion Logica | Tasa de Impuesto | Politica Fiscal |
| :---: | :---: | :---: | :---: | :--- |
| 1 (Verdadero) | 1 (Verdadero) | P Y Q (AND) | 0% | Exencion Total de Impuesto |
| 1 (Verdadero) | 0 (Falso) | P XOR Q | 8% | Impuesto Reducido |
| 0 (Falso) | 1 (Verdadero) | P XOR Q | 8% | Impuesto Reducido |
| 0 (Falso) | 0 (Falso) | NO P Y NO Q | 16% | Impuesto General |

### Formulas Financieras
* **Monto del Impuesto:**  
  `Monto Impuesto = Precio Base * Porcentaje Impuesto`
* **Total a Pagar:**  
  `Total a Pagar = Precio Base + Monto Impuesto`

### Pseudocodigo
```text
INICIO
    Repetir
        Leer precioBase
        Si precioBase no es numero o precioBase <= 0 entonces
            Mostrar "Error: el precio debe ser numerico y mayor a cero"
        Sino Si precioBase supera el limite maximo entonces
            Mostrar "Error: el precio es demasiado grande"
        Sino
            precioValido = Verdadero
        FinSi
    Hasta que precioValido sea Verdadero

    Repetir
        Leer p (0 o 1)
    Hasta que p sea 0 o 1

    Repetir
        Leer q (0 o 1)
    Hasta que q sea 0 o 1

    proposicionP = (p == 1)
    proposicionQ = (q == 1)

    Si proposicionP Y proposicionQ entonces
        porcentajeImpuesto = 0.00
        politica = "Exencion Total de Impuesto"
    Sino Si proposicionP XOR proposicionQ entonces
        porcentajeImpuesto = 0.08
        politica = "Impuesto Reducido"
    Sino
        porcentajeImpuesto = 0.16
        politica = "Impuesto General"
    FinSi

    montoImpuesto = precioBase * porcentajeImpuesto
    totalPagar = precioBase + montoImpuesto

    Mostrar desglose de resultados, impuesto y totalPagar
FIN