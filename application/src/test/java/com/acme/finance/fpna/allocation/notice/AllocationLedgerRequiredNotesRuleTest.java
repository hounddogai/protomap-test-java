package com.acme.finance.fpna.allocation.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationLedgerRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        AllocationLedgerRequiredNotesRule rule = new AllocationLedgerRequiredNotesRule("allocation ledger needs a value");
        AllocationLedger item = AllocationLedgers.newAllocationLedger("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
