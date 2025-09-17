package BasePackage;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class base {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeClass
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();   // single tab for test
        page.navigate("https://weaversweb.org/");
        
    }

    // @AfterClass
    // public void tearDown() {
    //     if (browser != null) {
    //         browser.close();
    //     }
    //     if (playwright != null) {
    //         playwright.close();
    //     }
    // }
}