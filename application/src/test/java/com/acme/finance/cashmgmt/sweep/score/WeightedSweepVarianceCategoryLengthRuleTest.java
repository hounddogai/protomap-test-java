package com.acme.finance.cashmgmt.sweep.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSweepVarianceCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        WeightedSweepVarianceCategoryLengthRule rule = new WeightedSweepVarianceCategoryLengthRule(86400);
        WeightedSweepVariance item = WeightedSweepVariances.newWeightedSweepVariance("x", "y");
        item.setCategory("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
