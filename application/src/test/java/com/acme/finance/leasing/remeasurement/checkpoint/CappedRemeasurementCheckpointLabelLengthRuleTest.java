package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedRemeasurementCheckpointLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CappedRemeasurementCheckpointLabelLengthRule rule = new CappedRemeasurementCheckpointLabelLengthRule(16);
        CappedRemeasurementCheckpoint item = CappedRemeasurementCheckpoints.newCappedRemeasurementCheckpoint("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
