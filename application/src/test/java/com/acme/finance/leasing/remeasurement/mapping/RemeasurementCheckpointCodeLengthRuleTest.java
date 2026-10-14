package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementCheckpointCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RemeasurementCheckpointCodeLengthRule rule = new RemeasurementCheckpointCodeLengthRule(1000);
        RemeasurementCheckpoint item = RemeasurementCheckpoints.newRemeasurementCheckpoint("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
