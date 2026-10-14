package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseThresholdCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        PeriodCloseThresholdCurrencyLengthRule rule = new PeriodCloseThresholdCurrencyLengthRule(3600);
        PeriodCloseThreshold item = PeriodCloseThresholds.newPeriodCloseThreshold("x", "y");
        item.setCurrency("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
