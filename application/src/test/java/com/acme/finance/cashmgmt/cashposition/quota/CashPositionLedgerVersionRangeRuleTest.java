package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionLedgerVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        CashPositionLedgerVersionRangeRule rule = new CashPositionLedgerVersionRangeRule(16, 255);
        CashPositionLedger item = CashPositionLedgers.newCashPositionLedger("x", "y");
        item.setVersion(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
