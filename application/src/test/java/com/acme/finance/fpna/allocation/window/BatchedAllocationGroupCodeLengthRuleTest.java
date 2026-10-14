package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAllocationGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedAllocationGroupCodeLengthRule rule = new BatchedAllocationGroupCodeLengthRule(64);
        BatchedAllocationGroup item = BatchedAllocationGroups.newBatchedAllocationGroup("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
