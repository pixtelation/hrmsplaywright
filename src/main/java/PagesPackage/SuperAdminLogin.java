package PagesPackage;
import com.microsoft.playwright.Page;

public class SuperAdminLogin {
  public Page page;

     // Locators stored here
    private String emailField = "//input[@id='email']";
    private String passwordField = "//input[@id='password']";
    private String loginButton = "//button[@type='submit']";
    public String emailerrormsg = "(//p[@class='text-danger fs-6'])[1]";
    public String passerrormsg = "(//p[@class='text-danger fs-6'])[2]";
    public String toastmsg = "//h2[@id='swal2-title']";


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


    public String ShowEmailError()
    {
      return page.locator(emailField).textContent();
    }

    public String ShowPasswordError()
    {
      return page.locator(passwordField).textContent();
    }
}
