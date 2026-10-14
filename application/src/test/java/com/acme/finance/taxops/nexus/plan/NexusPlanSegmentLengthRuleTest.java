package com.acme.finance.taxops.nexus.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusPlanSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        NexusPlanSegmentLengthRule rule = new NexusPlanSegmentLengthRule(255);
        NexusPlan item = NexusPlans.newNexusPlan("x", "y");
        item.setSegment("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
