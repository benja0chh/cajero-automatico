benjamin caballeria
4 medio A
colegio el belloto
 03-06-2026

## Análisis del problema
Responde:

- ¿Qué necesitabas hacer?
  Desarrollar un cajero automático en Java que tenga un saldo inicial, un menú interactivo y permita consultar, depositar y retirar dinero de forma segura.
- ¿Cómo pensaste la solución?
- Centralizando todo en el método main mediante un bucle repetitivo para el menú y un switch-case para ejecutar las operaciones según la opción del usuario.
- ¿Qué dificultades tuviste?
- Mantener el saldo actualizado entre operaciones y asegurar que el programa no aceptara retiros mayores al dinero disponible.
  Investigación realizada

## Investigación realizada
- ¿Qué buscaste en internet?
- El uso de la clase Scanner para capturar datos por teclado y cómo estructurar un menú continuo en Java.
- ¿Qué conceptos aprendiste?
- El funcionamiento del bucle do-while para repetir el menú y el condicional if-else para validar montos.

## Uso de Inteligencia Artificial
- ¿Qué le preguntaste a la IA?
- Primero el código base del cajero y luego que simplificara la estructura para dejarla únicamente dentro del método main.
- ¿Qué respuesta te sirvió?
- El código optimizado que integró todo el flujo lógico dentro de un solo bloque de ejecución.
- ¿Tuviste que modificar el código?
- Sí, se simplificó la condición de salida utilizando directamente la variable numérica de la opción seleccionada.

## Explicación del código
Explica cómo funciona tu programa:
- Variables
- Se usó un double para controlar el saldo con decimales y un int para procesar la opción numérica seleccionada.
- Condiciones y menu
- Un switch evalúa la opción elegida. Dentro del retiro, un if-else verifica que el monto solicitado no supere el saldo disponible, bloqueando transacciones inválidas
- Ciclos
- Un bucle do-while mantiene el cajero activo y repite el menú de manera infinita hasta que el usuario digita la opción 4 para salir

## Mejora implementada
Describe la mejora que agregaste al sistema.
Se añadió "Validación de Montos Positivos y Opción por Defecto". El programa bloquea depósitos o retiros menores o iguales a cero, y la cláusula default alerta al usuario si ingresa un número fuera del rango 1-4 sin romper la ejecución del sistema.
Evidencia
Visualización: Al iniciar, la consola despliega el menú interactivo. Si el usuario consulta el saldo (opción 1), se imprime el valor en pantalla. Si intenta retirar más de lo debido (opción 3), el sistema frena la acción mostrando de inmediato el mensaje: "Error: Fondos insuficientes