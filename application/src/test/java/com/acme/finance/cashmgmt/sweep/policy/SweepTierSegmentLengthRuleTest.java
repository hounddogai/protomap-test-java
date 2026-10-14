package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepTierSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        SweepTierSegmentLengthRule rule = new SweepTierSegmentLengthRule(80);
        SweepTier item = SweepTiers.newSweepTier("x", "y");
        item.setSegment("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
