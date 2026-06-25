# Автотесты на основе BDD (Cucumber + JUnit 5)

Набор автоматизированных тестов для функционального тестирования сайта [intershop5.skillbox.ru](https://intershop5.skillbox.ru) на базе **Selenide**, **Cucumber** и **JUnit 5** в стиле BDD (Behavior-Driven Development).

## Содержание тестового покрытия

| Feature-файл              | Проверяемый функционал                     | Кол-во сценариев     |
|---------------------------|--------------------------------------------|----------------------|
| `IntershopAuth.feature`   | Авторизация с различными учетными данными  | 5 (включая Examples) |
| **Итого**                 |                                            | **5**                |

## Технологический стек
- **Java:** 24
- **Тестовый фреймворк:** JUnit 5 (JUnit Platform Suite)
- **BDD-фреймворк:** Cucumber 7.x
- **WebDriver:** Selenide 7.x (обёртка над Selenium WebDriver)
- **Браузер:** Google Chrome (настраивается в Hooks)
- **Сборка:** Maven
- **Ожидания:** Встроенные механизмы Selenide (`timeout`, `shouldHave`)

## Структура проекта
```text
autotest-cucumber/
│
├── pom.xml                                 # Конфигурация Maven
│
└── src/
    └── test/
        ├── java/                       
        │   ├── runners/
        │   │   └── RunCucumberTest.java   # Класс-раннер для запуска Cucumber-тестов
        │   │
        │   ├── steps/
        │   │   ├── AuthSteps.java         # Шаги для сценариев авторизации
        │   │   └── Hooks.java             # Блоки Before/After (настройка WebDriver, очистка)
        │   │
        │   └── pages/
        │       └── LoginPage.java         # Page Object для страницы авторизации
        │
        └── resources/
            └── features/
                └── IntershopAuth.feature  # Gherkin-сценарии авторизации
```
## Запуск тестов
### Подготовка
 ```bash
 # Убедитесь, что у вас установлен Google Chrome. Selenide автоматически загружает драйвер через WebDriverManager (встроенный механизм), поэтому ручная установка ChromeDriver не требуется.
 ``` 
### Запуск через IDE (IntelliJ IDEA)
1. Откройте класс-раннер RunCucumberTest.java
2. Кликните правой кнопкой → Run 'RunCucumberTest'
3. Либо выполните запуск через клик правой кнопкой на IntershopAuth.feature → Run

### Запуск через Maven
```bash
# Все тесты (Cucumber)
mvn test
# Запуск конкретного feature-файла
mvn test -Dcucumber.features=src/test/resources/features/IntershopAuth.feature
# Запуск с определённым тег-выражением (если добавлены тэги)
mvn test -Dcucumber.filter.tags="@smoke"
 ``` 

## Особенности реализации
### Page Object Model
- LoginPage — инкапсулирует селекторы и методы взаимодействия со страницей авторизации:
     - openAccountMenu() — открытие меню аккаунта
     - enterCredentials(username, password) — ввод логина/пароля
     - clickLoginButton() — нажатие кнопки входа
     - verifySuccessMessage(text) — проверка сообщения об успешном входе
     - verifyErrorMessage(text) — проверка сообщения об ошибке

### Селекторы
В проекте используются различные типы локаторов:
* CSS-селекторы: $(".account"), $("#username")
* Атрибуты: $("[name='login']")
* XPath: $x("//p[contains(text(),'Привет')]")


### Обработка сообщений
В шаге verifyMessage реализована условная логика:
* Если отображается элемент с ошибкой (.woocommerce-error) — проверяется сообщение об ошибке
* Иначе — проверяется сообщение об успешной авторизации

## Сценарии авторизации (Gherkin)
```gherkin
# language: ru
Функционал: Авторизация в личном кабинете

Структура сценария: Проверка входа с различными учетными данными
Дано пользователь находится на странице авторизации
Когда пользователь вводит логин "<login>" и пароль "<password>"
И пользователь нажимает кнопку "Войти"
Тогда система должна отобразить сообщение "<expected_message>"

    Примеры:
      | login        | password         | expected_message                                                        |
      | user29497694 | test             | Введённый пароль для пользователя user29497694 неверный. Забыли пароль? |
      |              | test             | Имя пользователя обязательно.                                           |
      | user29497694 |                  | Пароль обязателен.                                                      |
      | admin_user   | wrongPass        | Неизвестное имя пользователя.                                           |
      | user29497694 | 29497694@test.ru | Привет user29497694                                                     |
```

## Ограничения и зависимости
- Тесты завязаны на конкретное состояние сайта intershop5.skillbox.ru:
     - Существование тестового пользователя user29497694 с паролем 29497694@test.ru
     - Наличие элементов с селекторами .account, #username, #password, [name='login']
- Для успешного прохождения негативных сценариев требуется корректное отображение сообщений об ошибках (селектор .woocommerce-error)


## Скриншоты падающих тестов
Selenide автоматически создаёт скриншоты при падении тестов (настроено в Hooks через Configuration.screenshots = true).

По умолчанию скриншоты сохраняются в папку build/reports/tests/ (стандартное поведение Selenide).







