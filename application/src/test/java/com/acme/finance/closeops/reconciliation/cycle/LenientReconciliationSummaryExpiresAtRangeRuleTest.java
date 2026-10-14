package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientReconciliationSummaryExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        LenientReconciliationSummaryExpiresAtRangeRule rule = new LenientReconciliationSummaryExpiresAtRangeRule(80, 80);
        LenientReconciliationSummary item = LenientReconciliationSummaries.newLenientReconciliationSummary("x", "y");
        item.setExpiresAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
