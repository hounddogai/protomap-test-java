package com.acme.finance.investor.distribution.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictDistributionSummaryGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        StrictDistributionSummaryGraceDaysRangeRule rule = new StrictDistributionSummaryGraceDaysRangeRule(16, 80);
        StrictDistributionSummary item = StrictDistributionSummaries.newStrictDistributionSummary("x", "y");
        item.setGraceDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
