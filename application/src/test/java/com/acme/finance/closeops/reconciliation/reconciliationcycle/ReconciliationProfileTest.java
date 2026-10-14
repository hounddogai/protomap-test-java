package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationProfileTest {
    @Test
    void startsInDraft() {
        ReconciliationProfile item = ReconciliationProfiles.newReconciliationProfile("code-643", "label-621");
        assertEquals(ReconciliationProfileStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ReconciliationProfile item = ReconciliationProfiles.newReconciliationProfile("code-643", "label-621");
        try {
            item.moveTo(ReconciliationProfileStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationProfileStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ReconciliationProfile item = ReconciliationProfiles.newReconciliationProfile("code-643", "label-621");
        item.setStatus(ReconciliationProfileStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationProfileStatus.DRAFT), "move");
    }
}
