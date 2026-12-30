package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    private final By title = By.xpath("//span[@class='title']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle(){
        return getText(title);
    }
}
