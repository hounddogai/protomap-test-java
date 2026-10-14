package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledLimitBreachSegmentPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        ScheduledLimitBreachSegmentPhoneLengthRule rule = new ScheduledLimitBreachSegmentPhoneLengthRule(255);
        ScheduledLimitBreachSegment item = ScheduledLimitBreachSegments.newScheduledLimitBreachSegment("x", "y");
        item.setPhone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
