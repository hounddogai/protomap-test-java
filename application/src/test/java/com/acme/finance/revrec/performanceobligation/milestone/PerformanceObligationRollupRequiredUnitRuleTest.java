package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationRollupRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        PerformanceObligationRollupRequiredUnitRule rule = new PerformanceObligationRollupRequiredUnitRule("performance obligation rollup needs a value");
        PerformanceObligationRollup item = PerformanceObligationRollups.newPerformanceObligationRollup("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
