package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusCheckpointRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        NexusCheckpointRequiredChecksumRule rule = new NexusCheckpointRequiredChecksumRule("nexus checkpoint needs an entry");
        NexusCheckpoint item = NexusCheckpoints.newNexusCheckpoint("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
