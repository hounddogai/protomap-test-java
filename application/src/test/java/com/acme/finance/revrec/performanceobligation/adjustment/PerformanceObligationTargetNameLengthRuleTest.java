package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationTargetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PerformanceObligationTargetNameLengthRule rule = new PerformanceObligationTargetNameLengthRule(1000);
        PerformanceObligationTarget item = PerformanceObligationTargets.newPerformanceObligationTarget("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
