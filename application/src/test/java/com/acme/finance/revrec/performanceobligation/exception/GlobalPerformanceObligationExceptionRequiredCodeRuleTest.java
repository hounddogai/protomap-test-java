package com.acme.finance.revrec.performanceobligation.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalPerformanceObligationExceptionRequiredCodeRule rule = new GlobalPerformanceObligationExceptionRequiredCodeRule(
                "global performance obligation exception needs this field");
        GlobalPerformanceObligationException item = GlobalPerformanceObligationExceptions.newGlobalPerformanceObligationException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
