# Calculator REST API

REST API для выполнения математических операций, построенное на Spring Boot.

Создано для производственной практики на предприятии neoflex студентом группы 22290907/2091 ИСПО Чеботаревым Богданом.

## Функциональность

- **Сложение** - `/plus/{a}/{b}`
- **Вычитание** - `/minus/{a}/{b}`

## API Endpoints

### Сложение
GET /plus/{a}/{b}

**Пример:**
```bash
http://localhost:8080/plus/14/88
Ответ: 102
```

### Вычитание

GET /minus/{a}/{b}

**Пример:**

```bash
http://localhost:8080/minus/88/14
Ответ: 74
```

## 🛠 Технологии
Java 17

Spring Boot 3.0+

Maven

Swagger/OpenAPI 3

JUnit 5

## 📦 Запуск проекта
Клонируйте репозиторий

Запустите приложение:

```bash
./mvnw spring-boot:run
```
Откройте в браузере: http://localhost:8080

## 📖 Документация API
### Swagger UI
После запуска приложения документация доступна по адресу:
http://localhost:8080/swagger-ui.html

![Plus](screenshots/swagger1.png)
![Minus](screenshots/swagger2.png)

## 🧪 Тестирование
### Запуск тестов:

```bash
./mvnw test
```
## 📁 Структура проекта
```
src/
├── main/java/ru/neoflex/practice/
│   ├── controller/CalcController.java
│   └── PracticeApplication.java
└── test/java/ru/neoflex/practice/
    └── controller/CalcControllerTest.java
```