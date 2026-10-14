package com.acme.finance.closeops.reconciliation.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationPreferenceTest {
    @Test
    void startsInNew() {
        ReconciliationPreference item = ReconciliationPreferences.newReconciliationPreference("code-859", "name-698");
        assertEquals(ReconciliationPreferenceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ReconciliationPreference item = ReconciliationPreferences.newReconciliationPreference("code-859", "name-698");
        try {
            item.moveTo(ReconciliationPreferenceStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationPreferenceStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ReconciliationPreference item = ReconciliationPreferences.newReconciliationPreference("code-859", "name-698");
        item.setStatus(ReconciliationPreferenceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationPreferenceStatus.NEW), "move");
    }
}
