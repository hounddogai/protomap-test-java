package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DriverCheckpointRequiredCodeRule rule = new DriverCheckpointRequiredCodeRule("driver checkpoint needs a value");
        DriverCheckpoint item = DriverCheckpoints.newDriverCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
