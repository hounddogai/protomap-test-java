package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedSpendLimitSlotOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        BatchedSpendLimitSlotOwnerIdLengthRule rule = new BatchedSpendLimitSlotOwnerIdLengthRule(80);
        BatchedSpendLimitSlot item = BatchedSpendLimitSlots.newBatchedSpendLimitSlot("x", "y");
        item.setOwnerId("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
