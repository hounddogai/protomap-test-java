package com.acme.finance.closeops.periodclose.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePeriodCloseEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptivePeriodCloseEstimateCodeLengthRule rule = new AdaptivePeriodCloseEstimateCodeLengthRule(255);
        AdaptivePeriodCloseEstimate item = AdaptivePeriodCloseEstimates.newAdaptivePeriodCloseEstimate("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
