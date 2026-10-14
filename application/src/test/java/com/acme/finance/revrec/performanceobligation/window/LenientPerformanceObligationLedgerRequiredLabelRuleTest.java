package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationLedgerRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LenientPerformanceObligationLedgerRequiredLabelRule rule = new LenientPerformanceObligationLedgerRequiredLabelRule(
                "lenient performance obligation ledger needs a value");
        LenientPerformanceObligationLedger item = LenientPerformanceObligationLedgers.newLenientPerformanceObligationLedger("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
