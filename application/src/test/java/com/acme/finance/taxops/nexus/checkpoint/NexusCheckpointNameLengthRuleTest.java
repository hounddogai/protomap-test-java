package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusCheckpointNameLengthRuleTest {
    @Test
    void flagsALongName() {
        NexusCheckpointNameLengthRule rule = new NexusCheckpointNameLengthRule(255);
        NexusCheckpoint item = NexusCheckpoints.newNexusCheckpoint("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
