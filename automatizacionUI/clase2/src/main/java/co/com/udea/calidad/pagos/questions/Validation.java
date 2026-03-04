package co.com.udea.calidad.pagos.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import static co.com.udea.calidad.pagos.userinterfaces.GooglePage.TITLE_UDEA_HOMEPAGE;

public class Validation implements Question<String> {
    public Validation(){}

    @Override
    public String answeredBy(Actor actor) {
        String  msg = BrowseTheWeb.as(actor).find(TITLE_UDEA_HOMEPAGE).getText();
        return msg;
    }

    public static Validation theSite(){
        return new Validation();
    }
}