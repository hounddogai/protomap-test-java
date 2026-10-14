package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAllocationGroupRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        BatchedAllocationGroupRequiredOwnerIdRule rule = new BatchedAllocationGroupRequiredOwnerIdRule("batched allocation group needs this field");
        BatchedAllocationGroup item = BatchedAllocationGroups.newBatchedAllocationGroup("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
