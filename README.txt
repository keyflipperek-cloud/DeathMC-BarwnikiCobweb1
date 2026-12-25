DeathMC - Barwniki niszczace pajeczyny jak miecz
=================================================

Plugin jest przygotowany dla Paper 1.21.6 i Java 21.

BUDOWANIE PLIKU JAR:
1. Zainstaluj Maven i JDK 21 (jeśli nie masz ich na komputerze).
2. Otwórz terminal w folderze projektu, tam gdzie jest pom.xml.
3. Wpisz: mvn clean package
4. Gotowy plik znajdziesz w: target/deathmc-barwniki-cobweb-1.0.0.jar

INSTALACJA:
1. Wyłącz serwer.
2. Usuń poprzedni plik barwniki.sk lub wyłącz go komendą /sk disable barwniki.
3. Wgraj JAR do plugins/.
4. Uruchom serwer ponownie.

DZIALANIE:
- Obsługuje wszystkie 16 barwników.
- Pajęczyna jest niszczona z szybkością 15, tak jak przy mieczu.
- Nie usuwa bloku na kliknięcie; używa normalnego postępu kopania.
- Nie zużywa trwałości barwnika.
- Nie zmienia szybkości kopania innych bloków.
- Barwniki dostają komponent narzędzia automatycznie po pojawieniu się
  w ekwipunku gracza.

UWAGA:
To jest projekt źródłowy do zbudowania JAR, a nie gotowy plik JAR.
