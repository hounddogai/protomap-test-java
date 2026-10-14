package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationRollupContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        PerformanceObligationRollupContactEmailLengthRule rule = new PerformanceObligationRollupContactEmailLengthRule(1000);
        PerformanceObligationRollup item = PerformanceObligationRollups.newPerformanceObligationRollup("x", "y");
        item.setContactEmail("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
