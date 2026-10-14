package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationExceptionCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        TieredPerformanceObligationExceptionCapacityRangeRule rule = new TieredPerformanceObligationExceptionCapacityRangeRule(64, 255);
        TieredPerformanceObligationException item = TieredPerformanceObligationExceptions.newTieredPerformanceObligationException("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
