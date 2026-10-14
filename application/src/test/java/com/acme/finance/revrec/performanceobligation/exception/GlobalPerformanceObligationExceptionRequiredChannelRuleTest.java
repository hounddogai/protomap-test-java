package com.acme.finance.revrec.performanceobligation.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationExceptionRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        GlobalPerformanceObligationExceptionRequiredChannelRule rule = new GlobalPerformanceObligationExceptionRequiredChannelRule(
                "global performance obligation exception needs this field");
        GlobalPerformanceObligationException item = GlobalPerformanceObligationExceptions.newGlobalPerformanceObligationException("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
