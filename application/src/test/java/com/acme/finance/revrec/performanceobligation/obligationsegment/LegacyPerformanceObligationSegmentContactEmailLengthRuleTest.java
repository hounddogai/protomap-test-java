package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPerformanceObligationSegmentContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        LegacyPerformanceObligationSegmentContactEmailLengthRule rule = new LegacyPerformanceObligationSegmentContactEmailLengthRule(64);
        LegacyPerformanceObligationSegment item = LegacyPerformanceObligationSegments.newLegacyPerformanceObligationSegment("x", "y");
        item.setContactEmail("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
