package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPerformanceObligationCheckpointCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictPerformanceObligationCheckpointCodeLengthRule rule = new StrictPerformanceObligationCheckpointCodeLengthRule(32);
        StrictPerformanceObligationCheckpoint item = StrictPerformanceObligationCheckpoints.newStrictPerformanceObligationCheckpoint("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
