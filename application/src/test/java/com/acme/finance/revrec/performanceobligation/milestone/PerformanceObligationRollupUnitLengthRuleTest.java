package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationRollupUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        PerformanceObligationRollupUnitLengthRule rule = new PerformanceObligationRollupUnitLengthRule(120);
        PerformanceObligationRollup item = PerformanceObligationRollups.newPerformanceObligationRollup("x", "y");
        item.setUnit("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
