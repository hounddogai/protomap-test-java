package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationCheckpointCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationCheckpointCodeLengthRule rule = new AllocationCheckpointCodeLengthRule(255);
        AllocationCheckpoint item = AllocationCheckpoints.newAllocationCheckpoint("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
