package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPerformanceObligationCheckpointCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        StrictPerformanceObligationCheckpointCeilingRangeRule rule = new StrictPerformanceObligationCheckpointCeilingRangeRule(5.2, 4253.0);
        StrictPerformanceObligationCheckpoint item = StrictPerformanceObligationCheckpoints.newStrictPerformanceObligationCheckpoint("x", "y");
        item.setCeiling(4254.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
