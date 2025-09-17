package Test;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import BasePackage.base;
import PagesPackage.SuperAdminLogin;

public class SuperAdminLoginTest extends base {

    SuperAdminLogin sa;


@Test
public void BlankLoginFlow()
{
        sa = new SuperAdminLogin(page);
        sa.ClickLogin();
       
        Assert.assertEquals(sa.ShowEmailError() , "The Email field is required");
        Assert.assertEquals(sa.ShowPasswordError(), "The Password field is required");
        
}




@Test //// Correct Login Flow
    public void PositiveLoginFlow()
    {
        

        sa.EnterEmail("admin@weavers-web.com");
        sa.EnterPassword("Admin@2050");
        sa.ClickLogin();

    }




}
