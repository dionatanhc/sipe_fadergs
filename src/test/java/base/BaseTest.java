package base;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import utils.DriverFactory;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseTest {

    private static final String URL_BASE =
            "https://www.lojasrenner.com.br";

    protected WebDriver driver;

    private final By btnAceitarPrivacidade =
            By.xpath(
                    "//button[contains(normalize-space(.), " +
                            "'Li, aceito os Termos de Uso')]"
            );

    @BeforeAll
    public void abrirNavegador() {
        driver = DriverFactory.criarDriver();
    }

    @BeforeEach
    public void prepararTeste() {
        driver.get(URL_BASE);

        aceitarPrivacidadeSeExistir();
    }

    @AfterEach
    public void limparEstadoDoNavegador() {
        if (driver == null) {
            return;
        }

        try {
            driver.switchTo().defaultContent();

            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            js.executeScript(
                    "window.localStorage.clear();" +
                            "window.sessionStorage.clear();"
            );

            driver.manage().deleteAllCookies();

        } catch (WebDriverException ignored) {
        }
    }

    @AfterAll
    public void fecharNavegador() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    private void aceitarPrivacidadeSeExistir() {
        try {
            var botoes =
                    driver.findElements(btnAceitarPrivacidade);

            if (!botoes.isEmpty()) {
                WebElement botao = botoes.get(0);

                ((JavascriptExecutor) driver)
                        .executeScript(
                                "arguments[0].click();",
                                botao
                        );
            }

        } catch (WebDriverException ignored) {
        }
    }
}