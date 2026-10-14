package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAllocationLedgerRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ManualAllocationLedgerRequiredLabelRule rule = new ManualAllocationLedgerRequiredLabelRule("manual allocation ledger needs a value");
        ManualAllocationLedger item = ManualAllocationLedgers.newManualAllocationLedger("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
