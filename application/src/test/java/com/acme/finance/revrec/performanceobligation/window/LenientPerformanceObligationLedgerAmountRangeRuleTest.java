package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationLedgerAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        LenientPerformanceObligationLedgerAmountRangeRule rule = new LenientPerformanceObligationLedgerAmountRangeRule(0.4, 2188.1);
        LenientPerformanceObligationLedger item = LenientPerformanceObligationLedgers.newLenientPerformanceObligationLedger("x", "y");
        item.setAmount(2189.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
