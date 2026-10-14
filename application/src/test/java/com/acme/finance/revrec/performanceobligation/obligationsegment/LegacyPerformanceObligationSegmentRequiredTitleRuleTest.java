package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPerformanceObligationSegmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LegacyPerformanceObligationSegmentRequiredTitleRule rule = new LegacyPerformanceObligationSegmentRequiredTitleRule(
                "legacy performance obligation segment needs a value");
        LegacyPerformanceObligationSegment item = LegacyPerformanceObligationSegments.newLegacyPerformanceObligationSegment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
