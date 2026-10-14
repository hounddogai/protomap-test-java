package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseEstimateDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PeriodCloseEstimateDurationMinutesRangeRule rule = new PeriodCloseEstimateDurationMinutesRangeRule(64, 80);
        PeriodCloseEstimate item = PeriodCloseEstimates.newPeriodCloseEstimate("x", "y");
        item.setDurationMinutes(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
