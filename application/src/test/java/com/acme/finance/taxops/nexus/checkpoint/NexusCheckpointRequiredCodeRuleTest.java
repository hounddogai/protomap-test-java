package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NexusCheckpointRequiredCodeRule rule = new NexusCheckpointRequiredCodeRule("nexus checkpoint needs a value");
        NexusCheckpoint item = NexusCheckpoints.newNexusCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
