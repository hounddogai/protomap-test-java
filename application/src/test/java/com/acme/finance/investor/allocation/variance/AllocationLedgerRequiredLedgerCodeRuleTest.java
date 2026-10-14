package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationLedgerRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        AllocationLedgerRequiredLedgerCodeRule rule = new AllocationLedgerRequiredLedgerCodeRule("allocation ledger needs a value");
        AllocationLedger item = AllocationLedgers.newAllocationLedger("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
