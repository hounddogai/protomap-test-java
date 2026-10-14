package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedSpendLimitSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedSpendLimitSlotCodeLengthRule rule = new BatchedSpendLimitSlotCodeLengthRule(255);
        BatchedSpendLimitSlot item = BatchedSpendLimitSlots.newBatchedSpendLimitSlot("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
