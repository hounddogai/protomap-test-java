package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusCheckpointRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        NexusCheckpointRequiredNameRule rule = new NexusCheckpointRequiredNameRule("nexus checkpoint needs a value");
        NexusCheckpoint item = NexusCheckpoints.newNexusCheckpoint("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
