Feature: Poprawne logowanie użytkownika

  Scenario Outline: Użytkownik używając poprawnych danych loguje się na sklep
    Given Użytkownik jest na stronie logowania
    * Użytkownik wprowadza poprawne "<username>" oraz "<password>" dane i wciska logowanie
    * Użytkownik zostaje przekierowany na stronę główną sklepu

    Examples:
      | username      | password     |
      | standard_user | secret_sauce |


