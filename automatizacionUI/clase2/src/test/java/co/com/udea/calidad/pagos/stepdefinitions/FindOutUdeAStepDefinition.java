package co.com.udea.calidad.pagos.stepdefinitions;

import co.com.udea.calidad.pagos.questions.Validation;
import co.com.udea.calidad.pagos.tasks.FindOutThe;
import co.com.udea.calidad.pagos.tasks.OpenThe;
import co.com.udea.calidad.pagos.userinterfaces.GooglePage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.hamcrest.Matchers;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.actors.OnStage.setTheStage;

public class FindOutUdeAStepDefinition {

    public final Actor student = Actor.named("david");

    @Managed(driver = "chrome",uniqueSession = true)
    public WebDriver theDriver;

    @Before
    public void setup(){
        student.can(BrowseTheWeb.with(theDriver));
        setTheStage(new OnlineCast());

    }

    @Given("I am in the google page")
    public void iAmInTheGooglePage() {
        student.attemptsTo(OpenThe.browser(new GooglePage()));
    }
    @When("I search U de A word in the Google search eng")
    public void iSearchUDeAWordInTheGoogleSearchEng() {
      student.attemptsTo(FindOutThe.wordKey());
    }
    @Then("I can see the official udea link")
    public void iCanSeeTheOfficialUdeaLink() {
        GivenWhenThen.then(student).should(GivenWhenThen.seeThat(Validation.theSite(), Matchers.containsString("Actualidad")));
    }

}
