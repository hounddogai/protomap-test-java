package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationExceptionAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        DefaultPerformanceObligationExceptionAmountRangeRule rule = new DefaultPerformanceObligationExceptionAmountRangeRule(9.3, 3516.8);
        DefaultPerformanceObligationException item = DefaultPerformanceObligationExceptions.newDefaultPerformanceObligationException("x", "y");
        item.setAmount(3518.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
