package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationLedgerPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        AllocationLedgerPhoneLengthRule rule = new AllocationLedgerPhoneLengthRule(255);
        AllocationLedger item = AllocationLedgers.newAllocationLedger("x", "y");
        item.setPhone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
