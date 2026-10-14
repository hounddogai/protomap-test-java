package com.acme.finance.revrec.performanceobligation.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationExceptionCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        GlobalPerformanceObligationExceptionCapacityRangeRule rule = new GlobalPerformanceObligationExceptionCapacityRangeRule(120, 255);
        GlobalPerformanceObligationException item = GlobalPerformanceObligationExceptions.newGlobalPerformanceObligationException("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
