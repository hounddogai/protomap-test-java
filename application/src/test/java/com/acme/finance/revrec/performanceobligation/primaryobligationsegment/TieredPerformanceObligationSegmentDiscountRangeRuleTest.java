package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationSegmentDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        TieredPerformanceObligationSegmentDiscountRangeRule rule = new TieredPerformanceObligationSegmentDiscountRangeRule(3.5, 4394.5);
        TieredPerformanceObligationSegment item = TieredPerformanceObligationSegments.newTieredPerformanceObligationSegment("x", "y");
        item.setDiscount(4396.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
