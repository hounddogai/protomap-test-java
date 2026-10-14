package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationExceptionRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DefaultPerformanceObligationExceptionRequiredTitleRule rule = new DefaultPerformanceObligationExceptionRequiredTitleRule(
                "default performance obligation exception needs an entry");
        DefaultPerformanceObligationException item = DefaultPerformanceObligationExceptions.newDefaultPerformanceObligationException("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
