package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationManifestTest {
    @Test
    void startsInDraft() {
        ReconciliationManifest item = ReconciliationManifests.newReconciliationManifest("code-371", "title-799");
        assertEquals(ReconciliationManifestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ReconciliationManifest item = ReconciliationManifests.newReconciliationManifest("code-371", "title-799");
        try {
            item.moveTo(ReconciliationManifestStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationManifestStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ReconciliationManifest item = ReconciliationManifests.newReconciliationManifest("code-371", "title-799");
        item.setStatus(ReconciliationManifestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationManifestStatus.DRAFT), "move");
    }
}
