package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationSegmentPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        TieredPerformanceObligationSegmentPrincipalRangeRule rule = new TieredPerformanceObligationSegmentPrincipalRangeRule(9.6, 1791.7);
        TieredPerformanceObligationSegment item = TieredPerformanceObligationSegments.newTieredPerformanceObligationSegment("x", "y");
        item.setPrincipal(1793.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
