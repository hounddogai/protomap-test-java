package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPerformanceObligationCheckpointRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictPerformanceObligationCheckpointRequiredTitleRule rule = new StrictPerformanceObligationCheckpointRequiredTitleRule(
                "strict performance obligation checkpoint needs this field");
        StrictPerformanceObligationCheckpoint item = StrictPerformanceObligationCheckpoints.newStrictPerformanceObligationCheckpoint("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
