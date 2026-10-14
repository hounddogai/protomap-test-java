package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCapitalCallLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RegionalCapitalCallLedgerRequiredTitleRule rule = new RegionalCapitalCallLedgerRequiredTitleRule("regional capital call ledger needs this field");
        RegionalCapitalCallLedger item = RegionalCapitalCallLedgers.newRegionalCapitalCallLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
