package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationSegmentCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        TieredPerformanceObligationSegmentCeilingRangeRule rule = new TieredPerformanceObligationSegmentCeilingRangeRule(1.0, 2594.4);
        TieredPerformanceObligationSegment item = TieredPerformanceObligationSegments.newTieredPerformanceObligationSegment("x", "y");
        item.setCeiling(2595.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
