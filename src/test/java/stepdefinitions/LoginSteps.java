package stepdefinitions;

import io.cucumber.java.en.*;
import page.LoginPage;
import steps.Hooks;

import java.io.FileInputStream;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

public class LoginSteps {

    LoginPage loginPage = new LoginPage(Hooks.driver);
    Properties prop = new Properties();

    public LoginSteps() throws Exception {
        prop.load(new FileInputStream("src/test/resources/config/credentials.properties"));
    }

    @Given("el usuario abre la pagina")
    public void abrirPagina() {
        loginPage.open(prop.getProperty("baseUrl"));
    }

    @When("ingresa credenciales validas")
    public void loginValido() {
        loginPage.login(
                prop.getProperty("validUser"),
                prop.getProperty("validPassword"));
    }

    @When("ingresa credenciales invalidas")
    public void loginInvalido() {
        loginPage.login(
                prop.getProperty("invalidUser"),
                prop.getProperty("invalidPassword"));
    }

    @Then("debe ingresar al inventario")
    public void validarLoginExitoso() {
        assertTrue(Hooks.driver.getCurrentUrl().contains("inventory"));
    }

    @Then("debe mostrar mensaje de error")
    public void validarError() {
        assertTrue(loginPage.isErrorDisplayed());
    }
}