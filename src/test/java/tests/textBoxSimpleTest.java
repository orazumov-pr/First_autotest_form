package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class textBoxSimpleTest extends TestBase {


    @Test
    void successfulFillFormTest() {
        open("/text-box");

        $("#userName").setValue("Razumov Oleg");
        $("#userEmail").setValue("orazumov@mail.ru");
        $("#currentAddress").setValue("first user address");
        $("#permanentAddress").setValue("second user address");
        $("#submit").click();
    }
}
