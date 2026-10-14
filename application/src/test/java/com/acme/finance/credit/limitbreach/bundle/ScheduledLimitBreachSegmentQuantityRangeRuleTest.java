package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledLimitBreachSegmentQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ScheduledLimitBreachSegmentQuantityRangeRule rule = new ScheduledLimitBreachSegmentQuantityRangeRule(16, 120);
        ScheduledLimitBreachSegment item = ScheduledLimitBreachSegments.newScheduledLimitBreachSegment("x", "y");
        item.setQuantity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
