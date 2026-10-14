package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackReconciliationDraftExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        FallbackReconciliationDraftExposureRangeRule rule = new FallbackReconciliationDraftExposureRangeRule(6.9, 1877.2);
        FallbackReconciliationDraft item = FallbackReconciliationDrafts.newFallbackReconciliationDraft("x", "y");
        item.setExposure(1878.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
