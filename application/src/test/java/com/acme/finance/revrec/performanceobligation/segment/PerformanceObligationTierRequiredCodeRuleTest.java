package com.acme.finance.revrec.performanceobligation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PerformanceObligationTierRequiredCodeRule rule = new PerformanceObligationTierRequiredCodeRule("performance obligation tier needs an entry");
        PerformanceObligationTier item = PerformanceObligationTiers.newPerformanceObligationTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
