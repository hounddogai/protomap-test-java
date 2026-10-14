package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedRemeasurementCheckpointRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CappedRemeasurementCheckpointRequiredLabelRule rule = new CappedRemeasurementCheckpointRequiredLabelRule("capped remeasurement checkpoint needs this field");
        CappedRemeasurementCheckpoint item = CappedRemeasurementCheckpoints.newCappedRemeasurementCheckpoint("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
