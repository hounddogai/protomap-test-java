package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationExceptionInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        TieredPerformanceObligationExceptionInterestRateRangeRule rule = new TieredPerformanceObligationExceptionInterestRateRangeRule(6.2, 4609.6);
        TieredPerformanceObligationException item = TieredPerformanceObligationExceptions.newTieredPerformanceObligationException("x", "y");
        item.setInterestRate(4611.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
