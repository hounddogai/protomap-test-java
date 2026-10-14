package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAllocationGroupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BatchedAllocationGroupLabelLengthRule rule = new BatchedAllocationGroupLabelLengthRule(80);
        BatchedAllocationGroup item = BatchedAllocationGroups.newBatchedAllocationGroup("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
