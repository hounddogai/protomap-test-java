package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAllocationEntryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedAllocationEntryRequiredCodeRule rule = new BatchedAllocationEntryRequiredCodeRule("batched allocation entry needs an entry");
        BatchedAllocationEntry item = BatchedAllocationEntries.newBatchedAllocationEntry("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
