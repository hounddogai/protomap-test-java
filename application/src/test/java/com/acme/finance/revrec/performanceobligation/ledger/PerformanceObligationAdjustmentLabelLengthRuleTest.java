package com.acme.finance.revrec.performanceobligation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationAdjustmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PerformanceObligationAdjustmentLabelLengthRule rule = new PerformanceObligationAdjustmentLabelLengthRule(86400);
        PerformanceObligationAdjustment item = PerformanceObligationAdjustments.newPerformanceObligationAdjustment("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
