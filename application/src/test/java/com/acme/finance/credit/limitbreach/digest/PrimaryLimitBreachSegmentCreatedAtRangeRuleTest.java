package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryLimitBreachSegmentCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PrimaryLimitBreachSegmentCreatedAtRangeRule rule = new PrimaryLimitBreachSegmentCreatedAtRangeRule(120, 1000);
        PrimaryLimitBreachSegment item = PrimaryLimitBreachSegments.newPrimaryLimitBreachSegment("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
