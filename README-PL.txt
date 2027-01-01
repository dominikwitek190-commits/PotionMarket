POTION MARKET — Fabric 1.21.4
================================

To jest SZKIELET / pierwsza wersja źródłowa projektu, a nie gotowy plik .jar.
Nie został jeszcze skompilowany ani przetestowany na Anarchia.gg.

Funkcje prototypu:
- G otwiera menu ustawień.
- I włącza/wyłącza analizę.
- Analiza dotyczy tylko aktualnie otwartego okna handlu.
- Próbuje rozpoznawać mikstury i cenę z tekstu podpowiedzi.
- Zielone podświetlenie: cena mieści się w ustawionym przedziale.
- Czerwone podświetlenie: cena poza przedziałem.

Ograniczenia:
- Nie kupuje, nie potwierdza transakcji i nie klika stron.
- Nie rozpoznaje jeszcze konkretnych nazw/efektów mikstur.
- Minimalny/maksymalny zysk są na razie polami ustawień; do wyliczenia zysku
  potrzebny jest wiarygodny odczyt ceny sprzedaży z rynku.
- Format ceny w Anarchia.gg może być inny niż wzorzec w kodzie. Po pierwszym
  uruchomieniu trzeba go dopasować do rzeczywistego tooltipu.
- Nie uruchamiaj automatyzacji transakcji bez zgody administracji serwera.

Wymagania:
- Java 21
- Fabric Loader dla Minecraft 1.21.4
- Fabric API 1.21.4
- Gradle

Budowanie:
1. Rozpakuj projekt.
2. Otwórz folder w IntelliJ IDEA (lub terminalu z Gradle).
3. Uruchom: gradle build
4. Jeśli build się powiedzie, plik będzie w build/libs/potion-market-1.0.0.jar
5. Wrzuć JAR do .minecraft/mods razem z Fabric API.

Jeśli kompilacja zgłosi błąd API, prześlij dokładny komunikat — poprawimy projekt.
