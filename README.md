Sistema de Distribución de Alimentos - Documentación
📋 Listado de Requerimientos
🔧 Requerimientos Funcionales
RF01 - Gestión de Datos de Usuario
RF01.1: El sistema debe permitir el registro de nombre del usuario

RF01.2: El sistema debe validar y almacenar la edad del usuario

RF01.3: Todos los datos personales deben ser capturados de forma obligatoria

RF02 - Gestión de Datos del Vehículo
RF02.1: Registro de marca del vehículo de distribución

RF02.2: Captura del modelo del vehículo

RF02.3: Registro de la cilindrada del motor

RF02.4: Selección del tipo de combustible

RF02.5: Capacidad de pasajeros del vehículo

RF03 - Cálculo de Costos de Despacho
RF03.1: Cálculo automático basado en monto de compra

RF03.2: Aplicación de tarifas según distancia en km

RF03.3: Despacho gratis para compras >$50,000 hasta 20km

RF03.4: Tarifa preferencial ($150/km) para compras entre $25,000-$49,999

RF03.5: Tarifa estándar ($300/km) para compras menores a $25,000

RF04 - Visualización de Resultados
RF04.1: Mostrar resumen de datos del usuario

RF04.2: Exhibición de características del vehículo

RF04.3: Presentación clara del costo de despacho

RF04.4: Cálculo y muestra del total a pagar

⚙️ Requerimientos No Funcionales
RNF01 - Usabilidad
RNF01.1: Interfaz intuitiva y fácil de usar

RNF01.2: Mensajes claros y prompts comprensibles

RNF01.3: Flujo lógico de captura de datos

RNF02 - Rendimiento
RNF02.1: Tiempo de respuesta menor a 2 segundos

RNF02.2: Cálculos instantáneos de costos

RNF02.3: Manejo eficiente de memoria

RNF03 - Fiabilidad
RNF03.1: Validación de entradas numéricas

RNF03.2: Manejo de errores en captura de datos

RNF03.3: Prevención de caídas del sistema

RNF04 - Mantenibilidad
RNF04.1: Código bien documentado y comentado

RNF04.2: Estructura modular y escalable

RNF04.3: Facilidad para agregar nuevas funcionalidades

RNF05 - Seguridad
RNF05.1: Validación de tipos de datos

RNF05.2: Prevención de inyección de datos

RNF05.3: Manejo seguro de entrada del usuario

👥 Historias de Usuario
📦 HU01 - Registro de Datos Personales
Como usuario del sistema de distribución
Quiero poder registrar mis datos personales
Para que el sistema me identifique y personalice la experiencia

Criterios de Aceptación:

✅ El sistema debe solicitar nombre y edad

✅ La edad debe ser un número válido mayor a 18 años

✅ Todos los campos deben ser obligatorios

✅ Debe mostrar confirmación de los datos ingresados

Supuesto: Usuario con 30 años que ingresa sus datos para usar el servicio por primera vez

🚚 HU02 - Registro de Información del Vehículo
Como conductor/distribuidor
Quiero registrar las características de mi vehículo
Para que el sistema calcule adecuadamente las capacidades de distribución

Criterios de Aceptación:

✅ Debe capturar marca, modelo y cilindrada

✅ Debe registrar tipo de combustible (gasolina, diésel, eléctrico)

✅ Debe especificar capacidad de pasajeros

✅ Todos los datos deben mostrarse en el resumen final

Supuesto: Vehículo Toyota Hilux 2023, diesel, capacidad para 5 pasajeros

💰 HU03 - Cálculo de Costos de Despacho
Como usuario del sistema
Quiero que calcule automáticamente el costo de envío
Para conocer el total a pagar por mi pedido

Criterios de Aceptación:

✅ Debe aplicar descuento por monto de compra >$50,000

✅ Debe calcular costo por km según la tarifa correspondiente

✅ Debe mostrar el breakdown del cálculo

✅ Debe sumar correctamente al total final

Supuesto: Compra de $55,000 con distancia de 15km → despacho gratis

📊 HU04 - Visualización de Resumen Completo
Como usuario final
Quiero ver un resumen completo de toda la información
Para verificar que todos los datos sean correctos antes de confirmar

Criterios de Aceptación:

✅ Mustra datos personales y del vehículo

✅ Exhibe monto de compra y distancia

✅ Presenta costo de despacho calculado

✅ Muestra el total a pagar claramente

Supuesto: Resumen con todos los datos ingresados y cálculos realizados

🛡️ HU05 - Validación de Datos de Entrada
Como sistema
Quiero validar todas las entradas del usuario
Para prevenir errores y asegurar la integridad de los datos

Criterios de Aceptación:

✅ Debe validar que la edad sea numérica

✅ Debe evitar entradas vacías en campos obligatorios

✅ Debe manejar correctamente los saltos de línea

✅ Debe prevenir errores de formato

Supuesto: Usuario ingresa texto en campo numérico → sistema muestra error


Instalación y Ejecución
bash
# Compilar el programa
javac DistribuidoraAlimentos.java

# Ejecutar el programa
java DistribuidoraAlimentos
📝 Notas Técnicas
Desarrollado en Java 8 o superior

Utiliza Scanner para entrada de datos

Implementa validación básica de entradas

Sigue patrones de programación estructurada

🔄 Flujo del Programa
Captura datos personales → 2. Registra información del vehículo → 3. Calcula costo de despacho → 4. Muestra resultados finales


