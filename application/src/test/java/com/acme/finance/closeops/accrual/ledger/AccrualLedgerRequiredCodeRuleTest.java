package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AccrualLedgerRequiredCodeRule rule = new AccrualLedgerRequiredCodeRule("accrual ledger needs a value");
        AccrualLedger item = AccrualLedgers.newAccrualLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
