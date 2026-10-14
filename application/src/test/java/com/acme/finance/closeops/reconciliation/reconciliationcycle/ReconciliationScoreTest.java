package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationScoreTest {
    @Test
    void startsInNew() {
        ReconciliationScore item = ReconciliationScores.newReconciliationScore("code-722", "name-628");
        assertEquals(ReconciliationScoreStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        ReconciliationScore item = ReconciliationScores.newReconciliationScore("code-722", "name-628");
        try {
            item.moveTo(ReconciliationScoreStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationScoreStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ReconciliationScore item = ReconciliationScores.newReconciliationScore("code-722", "name-628");
        item.setStatus(ReconciliationScoreStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationScoreStatus.NEW), "move");
    }
}
