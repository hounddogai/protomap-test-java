package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementCheckpointChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        RemeasurementCheckpointChecksumLengthRule rule = new RemeasurementCheckpointChecksumLengthRule(120);
        RemeasurementCheckpoint item = RemeasurementCheckpoints.newRemeasurementCheckpoint("x", "y");
        item.setChecksum("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
