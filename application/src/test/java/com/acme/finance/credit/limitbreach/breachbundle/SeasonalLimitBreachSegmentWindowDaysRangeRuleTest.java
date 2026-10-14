package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalLimitBreachSegmentWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        SeasonalLimitBreachSegmentWindowDaysRangeRule rule = new SeasonalLimitBreachSegmentWindowDaysRangeRule(16, 120);
        SeasonalLimitBreachSegment item = SeasonalLimitBreachSegments.newSeasonalLimitBreachSegment("x", "y");
        item.setWindowDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
