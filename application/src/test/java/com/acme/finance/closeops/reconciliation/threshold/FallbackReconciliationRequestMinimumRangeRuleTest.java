package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackReconciliationRequestMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        FallbackReconciliationRequestMinimumRangeRule rule = new FallbackReconciliationRequestMinimumRangeRule(1.6, 3495.8);
        FallbackReconciliationRequest item = FallbackReconciliationRequests.newFallbackReconciliationRequest("x", "y");
        item.setMinimum(3497.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
