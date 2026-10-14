package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverCheckpointRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        DriverCheckpointRequiredChannelRule rule = new DriverCheckpointRequiredChannelRule("driver checkpoint needs this field");
        DriverCheckpoint item = DriverCheckpoints.newDriverCheckpoint("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
