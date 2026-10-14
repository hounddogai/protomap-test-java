package com.acme.finance.fpna.allocation.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationLedgerCodeLengthRule rule = new AllocationLedgerCodeLengthRule(80);
        AllocationLedger item = AllocationLedgers.newAllocationLedger("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
