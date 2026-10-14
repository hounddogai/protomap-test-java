package com.acme.finance.credit.limitbreach.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachSegmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LimitBreachSegmentRequiredNameRule rule = new LimitBreachSegmentRequiredNameRule("limit breach segment needs this field");
        LimitBreachSegment item = LimitBreachSegments.newLimitBreachSegment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
