package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientReconciliationSummaryExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        LenientReconciliationSummaryExposureRangeRule rule = new LenientReconciliationSummaryExposureRangeRule(2.9, 2092.1);
        LenientReconciliationSummary item = LenientReconciliationSummaries.newLenientReconciliationSummary("x", "y");
        item.setExposure(2093.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
