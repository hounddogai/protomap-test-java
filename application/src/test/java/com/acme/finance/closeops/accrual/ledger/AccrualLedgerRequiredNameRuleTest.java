package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualLedgerRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AccrualLedgerRequiredNameRule rule = new AccrualLedgerRequiredNameRule("accrual ledger needs an entry");
        AccrualLedger item = AccrualLedgers.newAccrualLedger("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
