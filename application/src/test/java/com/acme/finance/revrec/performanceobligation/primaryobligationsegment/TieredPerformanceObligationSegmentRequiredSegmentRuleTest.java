package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationSegmentRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        TieredPerformanceObligationSegmentRequiredSegmentRule rule = new TieredPerformanceObligationSegmentRequiredSegmentRule(
                "tiered performance obligation segment needs an entry");
        TieredPerformanceObligationSegment item = TieredPerformanceObligationSegments.newTieredPerformanceObligationSegment("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
