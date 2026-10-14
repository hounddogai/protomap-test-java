package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAllocationEntryRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        BatchedAllocationEntryRequiredLocaleRule rule = new BatchedAllocationEntryRequiredLocaleRule("batched allocation entry needs this field");
        BatchedAllocationEntry item = BatchedAllocationEntries.newBatchedAllocationEntry("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
