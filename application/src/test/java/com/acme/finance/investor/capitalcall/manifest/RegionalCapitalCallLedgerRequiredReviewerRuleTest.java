package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCapitalCallLedgerRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        RegionalCapitalCallLedgerRequiredReviewerRule rule = new RegionalCapitalCallLedgerRequiredReviewerRule("regional capital call ledger needs an entry");
        RegionalCapitalCallLedger item = RegionalCapitalCallLedgers.newRegionalCapitalCallLedger("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
