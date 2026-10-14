package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationLedgerRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        LenientPerformanceObligationLedgerRequiredSourceRule rule = new LenientPerformanceObligationLedgerRequiredSourceRule(
                "lenient performance obligation ledger needs a value");
        LenientPerformanceObligationLedger item = LenientPerformanceObligationLedgers.newLenientPerformanceObligationLedger("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
