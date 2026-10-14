package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationRollupLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        AllocationRollupLedgerCodeLengthRule rule = new AllocationRollupLedgerCodeLengthRule(1000);
        AllocationRollup item = AllocationRollups.newAllocationRollup("x", "y");
        item.setLedgerCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
