package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRatingSummaryRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ScheduledRatingSummaryRatioRangeRule rule = new ScheduledRatingSummaryRatioRangeRule(9.0, 3312.4);
        ScheduledRatingSummary item = ScheduledRatingSummaries.newScheduledRatingSummary("x", "y");
        item.setRatio(3313.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
