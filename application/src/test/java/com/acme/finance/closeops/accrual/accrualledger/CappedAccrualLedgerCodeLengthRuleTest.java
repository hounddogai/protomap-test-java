package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAccrualLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedAccrualLedgerCodeLengthRule rule = new CappedAccrualLedgerCodeLengthRule(16);
        CappedAccrualLedger item = CappedAccrualLedgers.newCappedAccrualLedger("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
