package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedNavThresholdTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WeightedNavThresholdTitleLengthRule rule = new WeightedNavThresholdTitleLengthRule(80);
        WeightedNavThreshold item = WeightedNavThresholds.newWeightedNavThreshold("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
