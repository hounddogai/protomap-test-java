package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseThresholdEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        PeriodCloseThresholdEntityCodeLengthRule rule = new PeriodCloseThresholdEntityCodeLengthRule(255);
        PeriodCloseThreshold item = PeriodCloseThresholds.newPeriodCloseThreshold("x", "y");
        item.setEntityCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
