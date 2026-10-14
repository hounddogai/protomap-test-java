package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCapitalCallLedgerAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        RegionalCapitalCallLedgerAmountRangeRule rule = new RegionalCapitalCallLedgerAmountRangeRule(9.9, 1713.7);
        RegionalCapitalCallLedger item = RegionalCapitalCallLedgers.newRegionalCapitalCallLedger("x", "y");
        item.setAmount(1715.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
