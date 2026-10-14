package com.acme.finance.closeops.periodclose.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePeriodCloseEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptivePeriodCloseEstimateRequiredCodeRule rule = new AdaptivePeriodCloseEstimateRequiredCodeRule("adaptive period close estimate needs a value");
        AdaptivePeriodCloseEstimate item = AdaptivePeriodCloseEstimates.newAdaptivePeriodCloseEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
