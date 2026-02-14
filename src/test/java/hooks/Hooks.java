package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.Base;

public class Hooks {

    @Before
    public void start() {
        Base.driver = new ChromeDriver();
        Base.driver.manage().window().maximize();
    }
    

    @After
    public void tearDown(Scenario scenario) throws Exception {
         
            byte[] screenshot =
                    ((TakesScreenshot) Base.driver).getScreenshotAs(OutputType.BYTES);
            

            Allure.addAttachment(
                    "Screenshot-"+ scenario.getName(),
                    new ByteArrayInputStream(screenshot)
            );
//            scenario.attach(screenshot,"image/png","ss");
        

        Base.driver.quit();
    }

}