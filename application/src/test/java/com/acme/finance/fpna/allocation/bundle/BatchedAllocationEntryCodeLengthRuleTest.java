package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAllocationEntryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedAllocationEntryCodeLengthRule rule = new BatchedAllocationEntryCodeLengthRule(16);
        BatchedAllocationEntry item = BatchedAllocationEntries.newBatchedAllocationEntry("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
