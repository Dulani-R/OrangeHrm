package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.DashboardPage;
import pageObjects.LoginPage;

public class LoginTest extends TestBase{

    @Test
    public void verifyLogin(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.setTxtUserName(p.getProperty("username"));
        loginPage.setTxtPassword(p.getProperty("password"));
        loginPage.clickLogin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        String dashboardLabel = dashboardPage.getDashboardLabel();
        Assert.assertEquals(dashboardLabel,p.getProperty("dashboard"),"Expected label is not matching");

    }
}
