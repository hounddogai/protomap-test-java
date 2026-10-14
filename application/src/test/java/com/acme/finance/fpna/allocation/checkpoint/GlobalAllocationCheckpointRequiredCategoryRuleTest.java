package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAllocationCheckpointRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        GlobalAllocationCheckpointRequiredCategoryRule rule = new GlobalAllocationCheckpointRequiredCategoryRule("global allocation checkpoint needs a value");
        GlobalAllocationCheckpoint item = GlobalAllocationCheckpoints.newGlobalAllocationCheckpoint("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
