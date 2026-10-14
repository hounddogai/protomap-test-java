package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationExceptionRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        ReconciliationExceptionRequiredNotesRule rule = new ReconciliationExceptionRequiredNotesRule("reconciliation exception needs this field");
        ReconciliationException item = ReconciliationExceptions.newReconciliationException("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
