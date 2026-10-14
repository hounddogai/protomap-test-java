package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationDigestTest {
    @Test
    void startsInDraft() {
        ReconciliationDigest item = ReconciliationDigests.newReconciliationDigest("code-456", "label-283");
        assertEquals(ReconciliationDigestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ReconciliationDigest item = ReconciliationDigests.newReconciliationDigest("code-456", "label-283");
        try {
            item.moveTo(ReconciliationDigestStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationDigestStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ReconciliationDigest item = ReconciliationDigests.newReconciliationDigest("code-456", "label-283");
        item.setStatus(ReconciliationDigestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationDigestStatus.DRAFT), "move");
    }
}
