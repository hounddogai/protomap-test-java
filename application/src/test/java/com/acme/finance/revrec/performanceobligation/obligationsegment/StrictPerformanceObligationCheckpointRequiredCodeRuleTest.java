package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPerformanceObligationCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictPerformanceObligationCheckpointRequiredCodeRule rule = new StrictPerformanceObligationCheckpointRequiredCodeRule(
                "strict performance obligation checkpoint needs this field");
        StrictPerformanceObligationCheckpoint item = StrictPerformanceObligationCheckpoints.newStrictPerformanceObligationCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
