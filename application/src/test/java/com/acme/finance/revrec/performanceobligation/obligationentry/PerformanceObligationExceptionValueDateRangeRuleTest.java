package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationExceptionValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        PerformanceObligationExceptionValueDateRangeRule rule = new PerformanceObligationExceptionValueDateRangeRule(16, 120);
        PerformanceObligationException item = PerformanceObligationExceptions.newPerformanceObligationException("x", "y");
        item.setValueDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
