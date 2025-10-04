import data.DataHelper;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;
import page.Dashboard;
import page.LoginPage;

import static com.codeborne.selenide.Selenide.open;
import static data.SQLHelper.*;

public class SQLTest {

    @AfterAll
    static void setCleanDatabase() {
        cleanDb();
    }

    @Test
    void shouldSuccessfulLogin() {
        open("http://localhost:9999");

        var loginPage = new LoginPage();
        var authInfo = DataHelper.getAuthInfo();
        var verificationPage = loginPage.validLogin(authInfo);
        var verificationCode = DataHelper.getVerificationCodeFor(authInfo);
        verificationPage.validVerify(verificationCode);
        new Dashboard("Личный кабинет");
    }

}
