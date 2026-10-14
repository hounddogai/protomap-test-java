package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedRemeasurementCheckpointMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        CappedRemeasurementCheckpointMinimumRangeRule rule = new CappedRemeasurementCheckpointMinimumRangeRule(8.1, 4113.9);
        CappedRemeasurementCheckpoint item = CappedRemeasurementCheckpoints.newCappedRemeasurementCheckpoint("x", "y");
        item.setMinimum(4115.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
