# Problema 1: Modulo Geometrico-Vectorial en el Plano Cartesiano

## 1. Enunciado y Proposito
El proposito de este programa es solicitar al usuario las coordenadas de dos puntos en un plano cartesiano bidimensional (Punto 1 y Punto 2), validar que los datos ingresados sean numericos y esten dentro de los limites permitidos, y calcular tanto los desplazamientos en cada eje (Delta X y Delta Y) como la distancia recta entre ambos puntos. Finalmente, el programa muestra los resultados calculados en la terminal y abre una ventana grafica donde dibuja el plano cartesiano, los ejes, la escala automatica, los dos puntos y la linea que los une.

---

## 2. Entradas y Salidas

### Entradas
* **Punto 1:** Texto con dos valores numericos separados por una coma, correspondientes a (x1, y1).
* **Punto 2:** Texto con dos valores numericos separados por una coma, correspondientes a (x2, y2).

### Tipos de datos y valores validos
* **Tipo de dato:** Numeros decimales de doble precision (double).
* **Valores validos:** Numeros reales finitos en el rango de -1,000,000 a 1,000,000. No se permiten letras, simbolos especiales, valores infinitos ni dejar campos vacios. Cada punto debe contener exactamente dos coordenadas.

### Salidas
* **En consola:**
  * Coordenadas leidas de ambos puntos.
  * Diferencia en el eje X (Delta X = x2 - x1).
  * Diferencia en el eje Y (Delta Y = y2 - y1).
  * Distancia euclidiana entre los dos puntos con 4 decimales.
  * Mensajes informativos si los puntos son identicos o si forman una linea vertical.
* **En ventana grafica:**
  * Ventana interactiva que muestra el plano centrado con sus ejes coordenados, los puntos marcados en rojo, el segmento en azul y sus coordenadas escritas.

---

## 3. Procedimiento de Solucion

### Formulas utilizadas
* **Diferencia en X:** Delta X = x2 - x1
* **Diferencia en Y:** Delta Y = y2 - y1
* **Distancia euclidiana:** Distancia = raiz_cuadrada((Delta X)^2 + (Delta Y)^2)
  *(En el codigo se utiliza de forma directa la funcion Math.hypot(deltaX, deltaY))*.
* **Escala grafica:** Escala = (minimo(ancho, alto) / 2 - 50) / valor_maximo_coordenada

### Pseudocodigo
```text
INICIO
    Repetir
        Leer punto1_texto
        Leer punto2_texto
        Separar punto1_texto por comas
        Separar punto2_texto por comas
        
        Si alguna entrada no tiene exactamente 2 elementos entonces
            Mostrar "Error: cada punto debe tener dos coordenadas"
            Reintentar
        FinSi
        
        Intentar convertir los textos a numeros decimales (x1, y1, x2, y2)
        Si la conversion falla entonces
            Mostrar "Error: debes ingresar solo numeros"
            Reintentar
        FinSi
        
        Si algun numero supera el rango de +/- 1000000 o no es finito entonces
            Mostrar "Error: coordenadas fuera del rango permitido"
            Reintentar
        Sino
            datosValidos = Verdadero
        FinSi
    Hasta que datosValidos sea Verdadero

    deltaX = x2 - x1
    deltaY = y2 - y1
    distancia = Math.hypot(deltaX, deltaY)

    Imprimir "Delta X: ", deltaX
    Imprimir "Delta Y: ", deltaY
    Imprimir "Distancia entre puntos: ", distancia

    Si x1 == x2 y y1 == y2 entonces
        Imprimir "Los puntos son identicos y la distancia es cero"
    Sino Si x1 == x2 entonces
        Imprimir "Los puntos forman una linea vertical"
    FinSi

    Llamar a mostrarGrafica(x1, y1, x2, y2)
FIN