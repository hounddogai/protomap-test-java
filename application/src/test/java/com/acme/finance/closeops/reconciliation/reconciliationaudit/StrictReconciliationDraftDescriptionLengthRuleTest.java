package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictReconciliationDraftDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        StrictReconciliationDraftDescriptionLengthRule rule = new StrictReconciliationDraftDescriptionLengthRule(3600);
        StrictReconciliationDraft item = StrictReconciliationDrafts.newStrictReconciliationDraft("x", "y");
        item.setDescription("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
