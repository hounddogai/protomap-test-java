package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLimitBreachSegmentSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        SeasonalLimitBreachSegmentSummaryLengthRule rule = new SeasonalLimitBreachSegmentSummaryLengthRule(86400);
        SeasonalLimitBreachSegment item = SeasonalLimitBreachSegments.newSeasonalLimitBreachSegment("x", "y");
        item.setSummary("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
