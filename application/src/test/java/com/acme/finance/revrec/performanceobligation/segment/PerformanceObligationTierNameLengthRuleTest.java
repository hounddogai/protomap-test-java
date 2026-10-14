package com.acme.finance.revrec.performanceobligation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationTierNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PerformanceObligationTierNameLengthRule rule = new PerformanceObligationTierNameLengthRule(16);
        PerformanceObligationTier item = PerformanceObligationTiers.newPerformanceObligationTier("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
