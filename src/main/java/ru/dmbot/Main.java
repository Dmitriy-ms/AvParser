package ru.dmbot;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.jsoup.nodes.Element;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.w3c.dom.ls.LSOutput;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        // Укажите путь к chromedriver
//        System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");


        //Для быстрой загрузки страницы
//        ChromeOptions options = new ChromeOptions();
//        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
//        WebDriver driver = new ChromeDriver(options);

        /*
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.avito.ru/moskva/avtomobili");
        // Maximize the screen (размер окна на максимум)
        driver.manage().window().maximize();

        // Stating the Javascript Executor driver
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll to bottom of page (прокрутка страницы)
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        String pageSource = driver.getPageSource(); // Получаем HTML страницы и записываем в строку

        driver.quit(); // Закрываем браузер

        Document document = Jsoup.parse(pageSource); // Преобразуем HTML в Document, HTML получили от Селениума
        */

        File input = new File("index.html"); // скачанный HTML, для отладки, передаем бебелеотке Jsoup
        Document document = Jsoup.parse(input, "UTF-8");

//        System.out.println(document.getAllElements());
//        boolean element = document.select("div.TASSv").isEmpty();
//        Elements elements = document.select("div.TASSv");
//            if (elements.isEmpty()) {
//                System.out.println("empty");
//            }
//            else {
//                elements.forEach(el -> {
//                    System.out.println(el.getAllElements());
//                });
//            }
//        Elements elems = document.select("div[class^=styles-singlePageWrapper]");


        Element elem = document.select("div#bx_serp-item-list").first(); // Получаем элемент со списком всех объявлений
//        styles-module-root-cfrVG styles-module-root_underlineOffset_size-m-ce9r8 styles-module-root_noVisited-U4swI styles-module-root_preset_black-VfJP4 - ссылка на товар
//        id bx_serp-item-list        class items-items-zOkHg - Это список всех объявлений
//        iva-item-content-fRmzq - карточки каждого объявления
//        iva-item-sliderLink - Картинка товара
//        styles-module-root // Название заголовка объявления
//        span class styles-module-size_l-kPWfk styles-module-size_l_dense-kvYNM - Цена товара
//        styles-module-root - Описание объявления

        if (elem != null) {
            Elements elementsContent = elem.select("div[class^= iva-item-content]"); // Получаем непосредственно карточки каждого объявления на странице ( их может быть много )
            for (Element element : elementsContent) { //Проходим по каждой карточке объявления
                String url = "https://www.avito.ru" + element.selectFirst("a[class^=styles-module-root]").attr("href"); //Получаем ссылку
                System.out.println("Ссылка на объявление: " + url);
                String urlImg = element.selectFirst("img[class^=photo-slider-image]").attr("src"); //Получаем картинку

                if (urlImg != null) {
                    System.out.println("Картинка по ссылке: " + urlImg);
                } else {
                    String srcSet = element.selectFirst("img[class^=photo-slider-image]").attr("srcset"); //Получаем картинку
                    System.out.println("Картинка по ссылке: " + srcSet);
                }

                String title = element.selectFirst("div[class^=styles-module-root]").text(); //Получаем название объявления
                if (title != null) {
                    System.out.println("Название объявления: " + title);
                }

                String price = element.selectFirst("span[class^=styles-module-size]").text(); //Получаем цену объявления
                if (price != null) {
                    System.out.println("Цена объявления: " + price);
                }

//                String description = element.selectFirst("p[class^=styles-module-root]").text(); //Получаем описание объявления
                String description = ""; //Получаем описание объявления

                Element descriptionDiv = element.selectFirst("div[class^=iva-item-bottomBlock]");
                if (descriptionDiv != null) {
                    description = descriptionDiv.selectFirst("p").text().toString();
//                    description = descriptionDiv.getAllElements().toString(); [class^=styles-module-root]
                    System.out.println("Описание объявления: " + description);

                }
                System.out.println("***********************************************************");
            }


//            Element span = elem.select("span[class^=styles-module-size]").first();
//            if (span != null) {
//                System.out.println(span.text());
//            }
        }

//        document.select("div.catalog-item").forEach(element -> {
//            String title = element.select("a.snippet-link").text();
//            String price = element.select("meta[itemprop='price']").attr("content");
//            System.out.println("Title: " + title + ", Price: " + price);
//            System.out.println(element.getAllElements());
//        });


//        // Ждем загрузки страницы (лучше использовать ожидания WebDriverWait для надежности)
//        try {
//            Thread.sleep(5000); // для примера, лучше заменить явным ожиданием
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//
//        // Получаем список элементов объявлений (пример селектора, уточните по странице)
//        List<WebElement> items = driver.findElements(By.cssSelector("div.catalog-item"));
//
////        for (WebElement item : items) {
////            String title = item.findElement(By.cssSelector("a.snippet-link")).getText();
////            String price = item.findElement(By.cssSelector("meta[itemprop='price']")).getAttribute("content");
////            System.out.println("Title: " + title + ", Price: " + price);
////        }
//
//        for (WebElement item : items) {
//            System.out.println(item.getTagName());
//        }
//
//        driver.quit();
//        System.out.println("Hello world!");

    }
}