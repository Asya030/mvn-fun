package com.mycompany.app;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

class FactorizerImpl implements Factorizer {

    private static FactorizerImpl instance = null;

    private FactorizerImpl() {}

    static FactorizerImpl getInstance() {
        if (instance == null) {
            instance = new FactorizerImpl();
        }
        return instance;
    }

    @Override
    public void run(String[] args) {
        Stream.of(args).forEach(arg -> {
            try {
                Long n = Long.parseLong(arg);
                List<Integer> factors = factorize(n);
                boolean isPrime = factors.size() == 1;
                System.out.println(String.format(" - n=%s -> %s%s",
                    arg, factors, isPrime ? " (isPrime)" : ""));
            } catch (NumberFormatException e) {
                System.out.println(" - n=" + arg + " -> [] (isPrime)");
            }
        });
    }

    @Override
    public List<Integer> factorize(Long n) {
        if (n < 0) throw new IllegalArgumentException("illegal negative parameter: n");
        List<Integer> factors = new ArrayList<>();
        if (n <= 1) return factors;
        for (long i = 2; i * i <= n; i++) {
            while (n % i == 0) {
                factors.add((int) i);
                n /= i;
            }
        }
        if (n > 1) factors.add((int) (long) n);
        return factors;
    }
}
