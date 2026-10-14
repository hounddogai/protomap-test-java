package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReconciliationDraftRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackReconciliationDraftRequiredLabelRule rule = new FallbackReconciliationDraftRequiredLabelRule("fallback reconciliation draft needs an entry");
        FallbackReconciliationDraft item = FallbackReconciliationDrafts.newFallbackReconciliationDraft("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
