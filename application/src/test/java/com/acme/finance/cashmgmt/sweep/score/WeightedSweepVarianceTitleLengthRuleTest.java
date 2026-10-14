package com.acme.finance.cashmgmt.sweep.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSweepVarianceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WeightedSweepVarianceTitleLengthRule rule = new WeightedSweepVarianceTitleLengthRule(64);
        WeightedSweepVariance item = WeightedSweepVariances.newWeightedSweepVariance("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
