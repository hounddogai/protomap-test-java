package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationExceptionTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        FallbackPerformanceObligationExceptionTaxRateRangeRule rule = new FallbackPerformanceObligationExceptionTaxRateRangeRule(5.9, 2961.9);
        FallbackPerformanceObligationException item = FallbackPerformanceObligationExceptions.newFallbackPerformanceObligationException("x", "y");
        item.setTaxRate(2963.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
