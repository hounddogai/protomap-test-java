package com.acme.finance.credit.limitbreach.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachSegmentTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        LimitBreachSegmentTenorDaysRangeRule rule = new LimitBreachSegmentTenorDaysRangeRule(32, 120);
        LimitBreachSegment item = LimitBreachSegments.newLimitBreachSegment("x", "y");
        item.setTenorDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
