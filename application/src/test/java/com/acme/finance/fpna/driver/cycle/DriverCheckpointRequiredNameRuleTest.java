package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverCheckpointRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DriverCheckpointRequiredNameRule rule = new DriverCheckpointRequiredNameRule("driver checkpoint needs an entry");
        DriverCheckpoint item = DriverCheckpoints.newDriverCheckpoint("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
