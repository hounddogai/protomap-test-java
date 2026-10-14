package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationLedgerRequiredCodeRule rule = new AllocationLedgerRequiredCodeRule("allocation ledger needs an entry");
        AllocationLedger item = AllocationLedgers.newAllocationLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
