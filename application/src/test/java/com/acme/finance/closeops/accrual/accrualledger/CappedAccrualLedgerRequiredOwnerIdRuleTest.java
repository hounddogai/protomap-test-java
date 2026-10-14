package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAccrualLedgerRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        CappedAccrualLedgerRequiredOwnerIdRule rule = new CappedAccrualLedgerRequiredOwnerIdRule("capped accrual ledger needs this field");
        CappedAccrualLedger item = CappedAccrualLedgers.newCappedAccrualLedger("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
