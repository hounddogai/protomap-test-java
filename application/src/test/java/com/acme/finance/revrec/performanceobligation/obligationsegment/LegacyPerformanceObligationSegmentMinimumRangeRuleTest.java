package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPerformanceObligationSegmentMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        LegacyPerformanceObligationSegmentMinimumRangeRule rule = new LegacyPerformanceObligationSegmentMinimumRangeRule(5.9, 4194.9);
        LegacyPerformanceObligationSegment item = LegacyPerformanceObligationSegments.newLegacyPerformanceObligationSegment("x", "y");
        item.setMinimum(4196.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
