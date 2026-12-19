# Speed Cuba

Aplicación Android para medir la calidad de conexión desde Cuba, con dos modalidades claramente separadas:

- **Prueba nacional (candidata a tarifa cero):** servidores cubanos como ETECSA, Antivirus UCLV y Granma. No se anunciará como gratuita hasta verificar técnicamente y con el operador que el tráfico no descuenta datos.
- **Prueba internacional:** proveedores externos, inicialmente Cloudflare y comprobaciones de conectividad como Google.

## Estado

Inicio del proyecto. Esta primera etapa establece la base Android y la interfaz. Los servidores nacionales requieren endpoints de prueba autorizados y validación de consumo antes de habilitar mediciones de velocidad.

## Requisitos

- Android 8.0 (API 26) o superior.
- Kotlin, Jetpack Compose y Material 3.
- Historial local; sin registro obligatorio.

## Métricas previstas

Descarga, subida (cuando exista endpoint compatible), latencia, jitter, pérdida de paquetes y volumen de datos consumido.

## Principio importante

Un dominio accesible sin costo bajo una oferta específica no convierte automáticamente cualquier solicitud, descarga o prueba contra ese dominio en tráfico gratuito. La aplicación mostrará claramente el consumo y no prometerá tarifa cero sin verificación.
