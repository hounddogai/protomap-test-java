package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationLedgerCodeLengthRule rule = new AllocationLedgerCodeLengthRule(86400);
        AllocationLedger item = AllocationLedgers.newAllocationLedger("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
