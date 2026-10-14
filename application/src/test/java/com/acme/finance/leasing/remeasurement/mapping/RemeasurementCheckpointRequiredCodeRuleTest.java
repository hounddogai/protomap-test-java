package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RemeasurementCheckpointRequiredCodeRule rule = new RemeasurementCheckpointRequiredCodeRule("remeasurement checkpoint needs an entry");
        RemeasurementCheckpoint item = RemeasurementCheckpoints.newRemeasurementCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
