package com.acme.finance.closeops.periodclose.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePeriodCloseEstimateWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        AdaptivePeriodCloseEstimateWindowDaysRangeRule rule = new AdaptivePeriodCloseEstimateWindowDaysRangeRule(3600, 86400);
        AdaptivePeriodCloseEstimate item = AdaptivePeriodCloseEstimates.newAdaptivePeriodCloseEstimate("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
