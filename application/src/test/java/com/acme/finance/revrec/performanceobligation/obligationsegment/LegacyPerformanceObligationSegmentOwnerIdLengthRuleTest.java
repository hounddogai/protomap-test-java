package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPerformanceObligationSegmentOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        LegacyPerformanceObligationSegmentOwnerIdLengthRule rule = new LegacyPerformanceObligationSegmentOwnerIdLengthRule(255);
        LegacyPerformanceObligationSegment item = LegacyPerformanceObligationSegments.newLegacyPerformanceObligationSegment("x", "y");
        item.setOwnerId("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
