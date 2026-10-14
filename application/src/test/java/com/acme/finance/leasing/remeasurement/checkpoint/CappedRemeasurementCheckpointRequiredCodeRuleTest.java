package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedRemeasurementCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedRemeasurementCheckpointRequiredCodeRule rule = new CappedRemeasurementCheckpointRequiredCodeRule("capped remeasurement checkpoint needs this field");
        CappedRemeasurementCheckpoint item = CappedRemeasurementCheckpoints.newCappedRemeasurementCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
