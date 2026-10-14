package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepGroupSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        SweepGroupSegmentLengthRule rule = new SweepGroupSegmentLengthRule(64);
        SweepGroup item = SweepGroups.newSweepGroup("x", "y");
        item.setSegment("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
