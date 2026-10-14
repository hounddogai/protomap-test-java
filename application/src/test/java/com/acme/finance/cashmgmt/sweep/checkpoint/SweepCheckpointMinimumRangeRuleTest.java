package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepCheckpointMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        SweepCheckpointMinimumRangeRule rule = new SweepCheckpointMinimumRangeRule(6.9, 4935.0);
        SweepCheckpoint item = SweepCheckpoints.newSweepCheckpoint("x", "y");
        item.setMinimum(4936.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
