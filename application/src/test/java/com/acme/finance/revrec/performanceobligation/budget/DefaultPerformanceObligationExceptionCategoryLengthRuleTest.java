package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationExceptionCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        DefaultPerformanceObligationExceptionCategoryLengthRule rule = new DefaultPerformanceObligationExceptionCategoryLengthRule(86400);
        DefaultPerformanceObligationException item = DefaultPerformanceObligationExceptions.newDefaultPerformanceObligationException("x", "y");
        item.setCategory("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
