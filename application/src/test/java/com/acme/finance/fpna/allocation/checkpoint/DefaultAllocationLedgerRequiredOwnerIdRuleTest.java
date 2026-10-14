package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultAllocationLedgerRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        DefaultAllocationLedgerRequiredOwnerIdRule rule = new DefaultAllocationLedgerRequiredOwnerIdRule("default allocation ledger needs a value");
        DefaultAllocationLedger item = DefaultAllocationLedgers.newDefaultAllocationLedger("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
