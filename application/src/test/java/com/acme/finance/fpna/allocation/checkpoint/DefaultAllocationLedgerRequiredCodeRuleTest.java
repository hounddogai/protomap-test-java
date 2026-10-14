package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultAllocationLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultAllocationLedgerRequiredCodeRule rule = new DefaultAllocationLedgerRequiredCodeRule("default allocation ledger needs a value");
        DefaultAllocationLedger item = DefaultAllocationLedgers.newDefaultAllocationLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
