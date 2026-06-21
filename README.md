# ConvertValut

Android-приложение «Конвертер валют» для конвертации между RUB, USD и EUR.

## Возможности

- ввод суммы;
- выбор исходной и целевой валюты: RUB, USD, EUR;
- редактируемые курсы `USD → RUB` и `EUR → RUB`;
- конвертация через рубль, например `USD → RUB → EUR`;
- возврат исходной суммы при одинаковых валютах;
- сообщения об ошибках для пустого, нечислового и отрицательного ввода.

## Проверка бизнес-логики

```bash
javac -d /tmp/convertvalut-test \
  app/src/main/java/com/example/convertvalut/CurrencyConverter.java \
  app/src/test/java/com/example/convertvalut/CurrencyConverterTest.java && \
java -cp /tmp/convertvalut-test com.example.convertvalut.CurrencyConverterTest
```
