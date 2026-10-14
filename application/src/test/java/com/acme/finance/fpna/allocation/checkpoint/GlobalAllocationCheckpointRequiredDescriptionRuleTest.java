package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAllocationCheckpointRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        GlobalAllocationCheckpointRequiredDescriptionRule rule = new GlobalAllocationCheckpointRequiredDescriptionRule("global allocation checkpoint needs an entry");
        GlobalAllocationCheckpoint item = GlobalAllocationCheckpoints.newGlobalAllocationCheckpoint("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
