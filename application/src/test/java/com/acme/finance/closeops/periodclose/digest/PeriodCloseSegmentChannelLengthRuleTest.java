package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseSegmentChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        PeriodCloseSegmentChannelLengthRule rule = new PeriodCloseSegmentChannelLengthRule(32);
        PeriodCloseSegment item = PeriodCloseSegments.newPeriodCloseSegment("x", "y");
        item.setChannel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
