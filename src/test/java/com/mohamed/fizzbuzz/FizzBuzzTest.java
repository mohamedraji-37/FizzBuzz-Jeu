package com.mohamed.fizzbuzz;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;
/* Scénarios représentatifs (liste minimale) :

FizzBuzz.de(1)  -> "1"
FizzBuzz.de(2)  -> "2"
FizzBuzz.de(3)  -> "Fizz"
FizzBuzz.de(5)  -> "Buzz"
FizzBuzz.de(6)  -> "Fizz"
FizzBuzz.de(10) -> "Buzz"

FizzBuzz.de(15) -> "FizzBuzz" (généré pour tous les multiples de 3 et 5 à la fois)
Justification :
Les scénarios sont ordonnés du comportement le plus simple au plus complexe.
On valide d’abord le retour d’un nombre sans règle, puis chaque règle séparément
(multiples de 3 et de 5), avant de tester le cas combiné afin d’appliquer des baby steps sûrs.


*/


class FizzBuzzTest {
    private FizzBuzz fizzBuzz; // champ de la classe

    @BeforeEach
    public void setUp() {
        fizzBuzz = new FizzBuzz();  // initialisation avant chaque test
    }

    @Test


    public void Should_return_1_if_Number_is_1() {
        // GIVEN :préparer l’objet FizzBuzz (instancié dans @BeforeEach)

        // WHEN : on appelle la méthode ()
        String result = fizzBuzz.fizzBuzz_de(1);

        // THEN : le résultat attendu est "1"
        assertEquals("1", result);
    }
    @Test

    public void Should_return_2_if_Number_is_2() {
        // GIVEN :préparer l’objet FizzBuzz (instancié dans @BeforeEach)

        // WHEN : on appelle la méthode ()
        String result = fizzBuzz.fizzBuzz_de(2);

        // THEN : le résultat attendu est "2"
        assertEquals("2", result);
    }
    @Test

    public void Should_return_3_if_Number_is_3() {
        // GIVEN :préparer l’objet FizzBuzz (instancié dans @BeforeEach)

        // WHEN : on appelle la méthode ()
        String result = fizzBuzz.fizzBuzz_de(3);

        // THEN : le résultat attendu est "3"
        assertEquals("Fizz", result);
    }
    @Test

    public void Should_return_5_if_Number_is_5() {
        // GIVEN :préparer l’objet FizzBuzz (instancié dans @BeforeEach)

        // WHEN : on appelle la méthode ()
        String result = fizzBuzz.fizzBuzz_de(5);

        // THEN : le résultat attendu est "5"
        assertEquals("Buzz", result);

    }
    @Test

    public void Should_return_6_if_Number_is_6() {
        // GIVEN :préparer l’objet FizzBuzz (instancié dans @BeforeEach)

        // WHEN : on appelle la méthode ()
        String result = fizzBuzz.fizzBuzz_de(6);

        // THEN : le résultat attendu est "6"
        assertEquals("Fizz", result);

    }
    @Test

    public void Should_return_10_if_Number_is_10() {
        // GIVEN :préparer l’objet FizzBuzz (instancié dans @BeforeEach)

        // WHEN : on appelle la méthode ()
        String result = fizzBuzz.fizzBuzz_de(10);

        // THEN : le résultat attendu est "10"
        assertEquals("Buzz", result);

    }
    @Test
    public void Should_return_15_if_Number_is_15() {
        // GIVEN :préparer l’objet FizzBuzz (instancié dans @BeforeEach)

        // WHEN : on appelle la méthode ()
        String result = fizzBuzz.fizzBuzz_de(15);

        // THEN : le résultat attendu est "15"
        assertEquals("FizzBuzz", result);


    }

    }