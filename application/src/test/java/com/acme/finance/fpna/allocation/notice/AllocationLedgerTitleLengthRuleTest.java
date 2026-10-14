package com.acme.finance.fpna.allocation.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationLedgerTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AllocationLedgerTitleLengthRule rule = new AllocationLedgerTitleLengthRule(3600);
        AllocationLedger item = AllocationLedgers.newAllocationLedger("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
