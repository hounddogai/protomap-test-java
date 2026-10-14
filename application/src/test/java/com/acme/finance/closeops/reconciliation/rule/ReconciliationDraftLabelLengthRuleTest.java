package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationDraftLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ReconciliationDraftLabelLengthRule rule = new ReconciliationDraftLabelLengthRule(255);
        ReconciliationDraft item = ReconciliationDrafts.newReconciliationDraft("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
