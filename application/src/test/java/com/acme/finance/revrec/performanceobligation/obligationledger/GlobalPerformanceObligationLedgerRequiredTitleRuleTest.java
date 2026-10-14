package com.acme.finance.revrec.performanceobligation.obligationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalPerformanceObligationLedgerRequiredTitleRule rule = new GlobalPerformanceObligationLedgerRequiredTitleRule(
                "global performance obligation ledger needs an entry");
        GlobalPerformanceObligationLedger item = GlobalPerformanceObligationLedgers.newGlobalPerformanceObligationLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
