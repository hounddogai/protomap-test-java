package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPeriodCloseEstimateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WeightedPeriodCloseEstimateTitleLengthRule rule = new WeightedPeriodCloseEstimateTitleLengthRule(3600);
        WeightedPeriodCloseEstimate item = WeightedPeriodCloseEstimates.newWeightedPeriodCloseEstimate("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
