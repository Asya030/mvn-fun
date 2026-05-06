package com.mycompany.app;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.hamcrest.Matchers;
import static org.hamcrest.MatcherAssert.assertThat;


public class FactorizerTests {

    private final Factorizer factorizer = Factorizer.getInstance();
    private List<Integer> expected, actual;
    private long n;

    @Test @Order(100)
    void test100_factorize_case_n_is_0() {
        n = 0L;
        actual = factorizer.factorize(n);
        assertTrue(actual.isEmpty());
    }

    @Test @Order(101)
    void test101_factorize_case_n_is_1() {
        n = 1L;
        actual = factorizer.factorize(n);
        assertTrue(actual.isEmpty());
    }

    @Test @Order(102)
    void test102_factorize_case_n_is_2() {
        n = 2L;
        expected = List.of(2);
        actual = factorizer.factorize(n);
        assertIterableEquals(expected, actual);
    }

    @Test @Order(103)
    void test103_factorize_case_n_is_3() {
        n = 3L;
        expected = List.of(3);
        actual = factorizer.factorize(n);
        assertIterableEquals(expected, actual);
    }

    @Test @Order(112)
    void test112_factorize_case_n_is_12() {
        n = 12L;
        expected = List.of(2, 2, 3);
        actual = factorizer.factorize(n);
        assertThat(expected, Matchers.containsInAnyOrder(actual.toArray()));
    }

    @Test @Order(200)
    void test200_factorize_other_regular_cases() {
        Stream.of(
            new Object[]{4L,         List.of(2, 2)},
            new Object[]{27L,        List.of(3, 3, 3)},
            new Object[]{65536L,     List.of(2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2)},
            new Object[]{10952347L,  List.of(7, 23, 59, 1153)},
            new Object[]{100000039L, List.of(100000039)}
        ).forEach(row -> {
            long num = (Long) row[0];
            List<Integer> exp = (List<Integer>) row[1];
            List<Integer> act = factorizer.factorize(num);
            assertThat(exp, Matchers.containsInAnyOrder(act.toArray()));
        });
    }

    @Test @Order(300)
    void test300_factorize_corner_cases() {
        assertTrue(factorizer.factorize(0L).isEmpty());
        assertTrue(factorizer.factorize(2147483646L).size() > 0);
        assertTrue(factorizer.factorize(2147483647L).size() > 0);
    }

    @Test @Order(400)
    void test400_factorize_exception_cases() {
        Stream.of(-1L, -10L, -2147483648L).forEach(num -> {
            Exception ex = assertThrows(IllegalArgumentException.class,
                () -> factorizer.factorize(num));
            assertTrue(ex.getMessage().contains("negative"));
        });
    }
}
