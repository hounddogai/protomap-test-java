package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAllocationLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualAllocationLedgerCodeLengthRule rule = new ManualAllocationLedgerCodeLengthRule(120);
        ManualAllocationLedger item = ManualAllocationLedgers.newManualAllocationLedger("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
