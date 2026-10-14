package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackPerformanceObligationCycleRequiredCodeRule rule = new FallbackPerformanceObligationCycleRequiredCodeRule(
                "fallback performance obligation cycle needs this field");
        FallbackPerformanceObligationCycle item = FallbackPerformanceObligationCycles.newFallbackPerformanceObligationCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
