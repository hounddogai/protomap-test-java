package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionLedgerRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        CashPositionLedgerRequiredCountryRule rule = new CashPositionLedgerRequiredCountryRule("cash position ledger needs a value");
        CashPositionLedger item = CashPositionLedgers.newCashPositionLedger("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
