package com.mycompany.app;

import java.util.List;

public interface Factorizer {

    public void run(String[] args);

    public List<Integer> factorize(Long n);

    static Factorizer getInstance() {
        return FactorizerImpl.getInstance();
    }
}
