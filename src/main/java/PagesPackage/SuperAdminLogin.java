package PagesPackage;
import com.microsoft.playwright.Page;

public class SuperAdminLogin {
  public Page page;

     // Locators stored here
    private String emailField = "//input[@id='email']";
    private String passwordField = "//input[@id='password']";
    private String loginButton = "//button[@type='submit']";
    public String emailerrormsg = "//p[@class='text-danger fs-6']";
    public String passerrormsg = "//p[normalize-space()='The Password field is required']";
    public String toastmsg = "//h2[@id='swal2-title']";
    public String Welcome = "//span[normalize-space()='Welcome Back,']";


    public SuperAdminLogin(Page page)
    {
     this.page = page;
    }


    public void EnterEmail(String email)
    {
      page.locator(emailField).fill(email);
    }


    public void EnterPassword(String password)
    {
      page.locator(passwordField).fill(password);
    }

    public void ClickLogin()
    {
      page.locator(loginButton).click();
    }


    public String ShowEmailFunx()
    {
      return page.locator(emailerrormsg).textContent();
    }

    public String ShowPasswordFunx()
    {
      return page.locator(passerrormsg).textContent();
    }

    public String ShowToastFunx()
    {
      return page.locator(toastmsg).textContent();
    }

    public String WelcomeFunx()
    {
      return page.locator(Welcome).textContent();
    }

   



}
