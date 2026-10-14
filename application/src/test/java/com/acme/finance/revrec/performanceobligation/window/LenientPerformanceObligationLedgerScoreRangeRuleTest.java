package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationLedgerScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        LenientPerformanceObligationLedgerScoreRangeRule rule = new LenientPerformanceObligationLedgerScoreRangeRule(6.3, 3866.3);
        LenientPerformanceObligationLedger item = LenientPerformanceObligationLedgers.newLenientPerformanceObligationLedger("x", "y");
        item.setScore(3867.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
