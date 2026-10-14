package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualLedgerNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AccrualLedgerNameLengthRule rule = new AccrualLedgerNameLengthRule(3600);
        AccrualLedger item = AccrualLedgers.newAccrualLedger("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
