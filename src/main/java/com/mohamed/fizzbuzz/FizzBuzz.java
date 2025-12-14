package com.mohamed.fizzbuzz;

public class FizzBuzz {
    public String fizzBuzz_de(int number) {
      if(number==3) return "Fizz"; if(number%5==0)
            return "Buzz";

        return String.valueOf(number);

    }
}
