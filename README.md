# Automatización Web - SauceDemo

## Descripción
Proyecto de automatización web utilizando Karate Framework y Maven.
Se automatizan escenarios de Login y Compra en la web SauceDemo.

## Tecnologías
- Java 17
- Maven
- Karate Framework
- ChromeDriver

## Casos Automatizados

### Login
- Login exitoso (@happy)
- Login inválido (@unhappy)

### Compra
- Compra exitosa (@happy)
- Checkout sin datos obligatorios (@unhappy)

## Configuración
Las credenciales se almacenan en:
src/test/resources/config/credentials.json

## Ejecución

Ejecutar desde la raíz del proyecto:

mvn clean test

## Reportes

Los reportes se generan automáticamente en:

target/karate-reports/karate-summary.html