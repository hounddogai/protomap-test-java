package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationVarianceTest {
    @Test
    void startsInRequested() {
        ReconciliationVariance item = ReconciliationVariances.newReconciliationVariance("code-416", "label-93");
        assertEquals(ReconciliationVarianceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ReconciliationVariance item = ReconciliationVariances.newReconciliationVariance("code-416", "label-93");
        try {
            item.moveTo(ReconciliationVarianceStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationVarianceStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReconciliationVariance item = ReconciliationVariances.newReconciliationVariance("code-416", "label-93");
        item.setStatus(ReconciliationVarianceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationVarianceStatus.REQUESTED), "move");
    }
}
