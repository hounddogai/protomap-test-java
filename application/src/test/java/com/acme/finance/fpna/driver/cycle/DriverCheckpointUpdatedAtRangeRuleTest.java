package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverCheckpointUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        DriverCheckpointUpdatedAtRangeRule rule = new DriverCheckpointUpdatedAtRangeRule(120, 255);
        DriverCheckpoint item = DriverCheckpoints.newDriverCheckpoint("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
