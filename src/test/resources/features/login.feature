@login @smoke
Feature: Login SauceDemo

  Background:
    Given el usuario abre la pagina

  @happy
  Scenario: Login exitoso
    When ingresa credenciales validas
    Then debe ingresar al inventario

  @unhappy
  Scenario: Login invalido
    When ingresa credenciales invalidas
    Then debe mostrar mensaje de error