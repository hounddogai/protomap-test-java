package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepLedgerRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SweepLedgerRequiredLabelRule rule = new SweepLedgerRequiredLabelRule("sweep ledger needs an entry");
        SweepLedger item = SweepLedgers.newSweepLedger("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
