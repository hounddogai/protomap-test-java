package com.acme.finance.kit.numbers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class NumbersTest {
    @Test
    void clampsIntoRange() {
        assertEquals(10, Numbers.clamp(12, 0, 10), "high");
        assertEquals(0, Numbers.clamp(-3, 0, 10), "low");
        assertEquals(25.0, Numbers.percent(1.0, 4.0), "percent");
    }

    @Test
    void findsTheMedianByRank() {
        assertEquals(3.0, Numbers.percentile(new ArrayList<>(List.of(5.0, 1.0, 3.0)), 50.0), "median");
        assertEquals(0.0, Numbers.mean(new ArrayList<>()), "empty mean");
        assertThrows(RuntimeException.class, () -> Numbers.weightedMean(new ArrayList<>(List.of(1.0)), new ArrayList<>()), "mismatched weights");
    }
}
