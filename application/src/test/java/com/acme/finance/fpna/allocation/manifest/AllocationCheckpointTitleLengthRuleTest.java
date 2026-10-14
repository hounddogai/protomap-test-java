package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationCheckpointTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AllocationCheckpointTitleLengthRule rule = new AllocationCheckpointTitleLengthRule(120);
        AllocationCheckpoint item = AllocationCheckpoints.newAllocationCheckpoint("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
