package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPerformanceObligationThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingPerformanceObligationThresholdRequiredCodeRule rule = new RollingPerformanceObligationThresholdRequiredCodeRule(
                "rolling performance obligation threshold needs this field");
        RollingPerformanceObligationThreshold item = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
