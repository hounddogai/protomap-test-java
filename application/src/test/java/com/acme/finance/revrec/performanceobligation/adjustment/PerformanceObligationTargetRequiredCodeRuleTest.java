package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PerformanceObligationTargetRequiredCodeRule rule = new PerformanceObligationTargetRequiredCodeRule("performance obligation target needs an entry");
        PerformanceObligationTarget item = PerformanceObligationTargets.newPerformanceObligationTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
