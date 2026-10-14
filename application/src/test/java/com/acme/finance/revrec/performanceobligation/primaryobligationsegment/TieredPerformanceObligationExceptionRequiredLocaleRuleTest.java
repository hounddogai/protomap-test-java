package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationExceptionRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        TieredPerformanceObligationExceptionRequiredLocaleRule rule = new TieredPerformanceObligationExceptionRequiredLocaleRule(
                "tiered performance obligation exception needs this field");
        TieredPerformanceObligationException item = TieredPerformanceObligationExceptions.newTieredPerformanceObligationException("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
