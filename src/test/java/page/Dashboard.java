package page;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class Dashboard {
    public Dashboard(String text) {
        $(byText(text)).shouldBe(visible);
    }
}
