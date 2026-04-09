package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "./src/test/java/Feature",
		glue = "StepDefinition",
		plugin = {"pretty", "html:target/report.html"},
		monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests{

}
