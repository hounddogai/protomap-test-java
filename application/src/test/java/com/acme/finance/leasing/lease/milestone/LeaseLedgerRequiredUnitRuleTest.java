package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseLedgerRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        LeaseLedgerRequiredUnitRule rule = new LeaseLedgerRequiredUnitRule("lease ledger needs an entry");
        LeaseLedger item = LeaseLedgers.newLeaseLedger("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
