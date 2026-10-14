package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionLedgerRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        CashPositionLedgerRegionLengthRule rule = new CashPositionLedgerRegionLengthRule(255);
        CashPositionLedger item = CashPositionLedgers.newCashPositionLedger("x", "y");
        item.setRegion("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
