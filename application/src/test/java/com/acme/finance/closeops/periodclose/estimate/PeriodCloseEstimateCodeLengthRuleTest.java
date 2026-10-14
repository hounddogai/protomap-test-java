package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PeriodCloseEstimateCodeLengthRule rule = new PeriodCloseEstimateCodeLengthRule(120);
        PeriodCloseEstimate item = PeriodCloseEstimates.newPeriodCloseEstimate("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
