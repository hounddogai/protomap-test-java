package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PerformanceObligationExceptionCodeLengthRule rule = new PerformanceObligationExceptionCodeLengthRule(3600);
        PerformanceObligationException item = PerformanceObligationExceptions.newPerformanceObligationException("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
