package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictReconciliationDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictReconciliationDraftCodeLengthRule rule = new StrictReconciliationDraftCodeLengthRule(64);
        StrictReconciliationDraft item = StrictReconciliationDrafts.newStrictReconciliationDraft("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
