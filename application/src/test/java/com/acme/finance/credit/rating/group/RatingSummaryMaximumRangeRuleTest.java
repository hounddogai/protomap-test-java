package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingSummaryMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        RatingSummaryMaximumRangeRule rule = new RatingSummaryMaximumRangeRule(9.9, 2764.2);
        RatingSummary item = RatingSummaries.newRatingSummary("x", "y");
        item.setMaximum(2765.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
