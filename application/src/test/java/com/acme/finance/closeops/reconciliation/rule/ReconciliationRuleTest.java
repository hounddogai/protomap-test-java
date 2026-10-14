package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationRuleTest {
    @Test
    void startsInRequested() {
        ReconciliationRule item = ReconciliationRules.newReconciliationRule("code-638", "label-351");
        assertEquals(ReconciliationRuleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ReconciliationRule item = ReconciliationRules.newReconciliationRule("code-638", "label-351");
        try {
            item.moveTo(ReconciliationRuleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationRuleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReconciliationRule item = ReconciliationRules.newReconciliationRule("code-638", "label-351");
        item.setStatus(ReconciliationRuleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationRuleStatus.REQUESTED), "move");
    }
}
