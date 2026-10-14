package com.acme.finance.revrec.performanceobligation.obligationledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationLedgerMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        GlobalPerformanceObligationLedgerMarginRangeRule rule = new GlobalPerformanceObligationLedgerMarginRangeRule(5.4, 2440.3);
        GlobalPerformanceObligationLedger item = GlobalPerformanceObligationLedgers.newGlobalPerformanceObligationLedger("x", "y");
        item.setMargin(2441.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
