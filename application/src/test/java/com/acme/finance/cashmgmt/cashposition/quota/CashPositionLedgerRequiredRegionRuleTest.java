package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionLedgerRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        CashPositionLedgerRequiredRegionRule rule = new CashPositionLedgerRequiredRegionRule("cash position ledger needs a value");
        CashPositionLedger item = CashPositionLedgers.newCashPositionLedger("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
