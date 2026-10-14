package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAccrualLedgerEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        CappedAccrualLedgerEndsAtRangeRule rule = new CappedAccrualLedgerEndsAtRangeRule(64, 255);
        CappedAccrualLedger item = CappedAccrualLedgers.newCappedAccrualLedger("x", "y");
        item.setEndsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
