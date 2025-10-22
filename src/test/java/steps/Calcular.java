package steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.net.MalformedURLException;
import java.net.URL;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.options.BaseOptions;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;

public class Calcular {

    private AndroidDriver driver;

    private URL getUrl() {
        try {
            return new URL(
                    "https://oauth-rosinovais07-e2627:3bd12e11-3096-401e-aee0-a82bffb3a6d4@ondemand.us-west-1.saucelabs.com:443/wd/hub");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Before
    public void setUp() {
        var options = new BaseOptions()
                .amend("platformName", "Android")
                .amend("appium:platformVersion", "12.0")
                .amend("appium:deviceName", "Android GoogleAPI Emulator")
                .amend("appium:deviceOrientation", "portrait")
                .amend("appium:app", "storage:filename=Calculator_8.6.1 (625857114)_APKPure.apk")
                .amend("appium:appPackage", "com.google.android.calculator")
                .amend("appium:appActivity", "com.android.calculator2.Calculator")
                .amend("appium:automationName", "UiAutomator2")
                .amend("browserName", "")
                .amend("appium:ensureWebviewsHavePages", true)
                .amend("appium:nativeWebScreenshot", true)
                .amend("appium:newCommandTimeout", 3600)
                .amend("appium:connectHardwareKeyboard", true);

        driver = new AndroidDriver(this.getUrl(), options);
    }

    @After
    public void finalizar() throws InterruptedException {
        driver.quit();
        Thread.sleep(10000);
    }

    @Dado("que acesso a calculadora")
    public void que_acesso_a_calculadora() {

    }

    @E("faco a {string} de {int} e {int}")
    public void faco_a_de_e(String operacao, Integer num1, Integer num2) {
        for (char digito : num1.toString().toCharArray()) {
            driver.findElement(AppiumBy.accessibilityId(String.valueOf(digito))).click();
        }

        switch (operacao) {
            case "somar":
                driver.findElement(AppiumBy.accessibilityId("plus")).click();
                break;
            case "subtrair":
                driver.findElement(AppiumBy.accessibilityId("minus")).click();
                break;
            case "multiplicar":
                driver.findElement(AppiumBy.accessibilityId("multiply")).click();
                break;
            case "dividir":
                driver.findElement(AppiumBy.accessibilityId("divide")).click();
                break;
            default:
                throw new IllegalArgumentException("Operacao desconhecida: " + operacao);
        }

        for (char digito : num2.toString().toCharArray()) {
            driver.findElement(AppiumBy.accessibilityId(String.valueOf(digito))).click();
        }
    }

    @Quando("clico no botao igual")
    public void clico_no_botao_igual() {
        driver.findElement(AppiumBy.accessibilityId("equals")).click();
    }

    @Entao("verifico o resultado {int}")
    public void verifico_o_resultado(Integer int1) {
        String resultado = driver.findElement(AppiumBy.id("com.google.android.calculator:id/result_final")).getText();
        assertEquals(int1.toString(), resultado);
    }
}