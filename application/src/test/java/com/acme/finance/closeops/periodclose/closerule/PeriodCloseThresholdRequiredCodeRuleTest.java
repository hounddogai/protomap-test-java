package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PeriodCloseThresholdRequiredCodeRule rule = new PeriodCloseThresholdRequiredCodeRule("period close threshold needs a value");
        PeriodCloseThreshold item = PeriodCloseThresholds.newPeriodCloseThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
