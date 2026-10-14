package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAccrualManifestTest {
    @Test
    void startsInProposed() {
        PendingAccrualManifest item = PendingAccrualManifests.newPendingAccrualManifest("code-857", "title-587");
        assertEquals(PendingAccrualManifestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        PendingAccrualManifest item = PendingAccrualManifests.newPendingAccrualManifest("code-857", "title-587");
        try {
            item.moveTo(PendingAccrualManifestStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingAccrualManifestStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingAccrualManifest item = PendingAccrualManifests.newPendingAccrualManifest("code-857", "title-587");
        item.setStatus(PendingAccrualManifestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingAccrualManifestStatus.PROPOSED), "move");
    }
}
