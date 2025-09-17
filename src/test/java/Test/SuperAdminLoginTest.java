package Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import BasePackage.base;
import PagesPackage.SuperAdminLogin;

public class SuperAdminLoginTest extends base {

    SuperAdminLogin sa ;


@Test
public void LoginFlow()
{
          sa = new SuperAdminLogin(page);
        sa.EnterEmail("admin@weavers-web.com");
        sa.EnterPassword("Admin@2050");
        sa.ClickLogin();
 try {
        // wait up to 5s for ANY of the error messages
        page.waitForSelector(
            sa.emailerrormsg + " | " + sa.passerrormsg + " | " + sa.toastmsg,
            new Page.WaitForSelectorOptions().setTimeout(5000)
        );

        if (page.locator(sa.emailerrormsg).isVisible()) {
            Assert.assertEquals(sa.ShowEmailFunx(), "The Email field is required");
            System.out.println("Email is required");

        } else if (page.locator(sa.passerrormsg).isVisible()) {
            Assert.assertEquals(sa.ShowPasswordFunx(), "The Password field is required");
            System.out.println("Password is required");

        } else if (page.locator(sa.toastmsg).isVisible()) {
            Assert.assertEquals(sa.ShowToastFunx(), "Invalid email or password");
            System.out.println("Either Email Or Password is Invalid");
        }

    } catch (Exception e) {
        // If nothing appears = login success
        System.out.println("Logged in Successfully");
        if(page.locator(sa.WelcomeFunx()) != null){
            Assert.assertEquals(sa.WelcomeFunx(), "Welcome Back,");
            System.out.println(sa.WelcomeFunx());
        }
    }
}


}
