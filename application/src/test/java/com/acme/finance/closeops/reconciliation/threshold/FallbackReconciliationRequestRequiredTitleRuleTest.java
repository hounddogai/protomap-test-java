package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReconciliationRequestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FallbackReconciliationRequestRequiredTitleRule rule = new FallbackReconciliationRequestRequiredTitleRule("fallback reconciliation request needs this field");
        FallbackReconciliationRequest item = FallbackReconciliationRequests.newFallbackReconciliationRequest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
