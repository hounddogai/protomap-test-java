package com.acme.finance.closeops.accrual.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAccrualManifestTest {
    @Test
    void startsInDraft() {
        TieredAccrualManifest item = TieredAccrualManifests.newTieredAccrualManifest("code-92", "name-889");
        assertEquals(TieredAccrualManifestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        TieredAccrualManifest item = TieredAccrualManifests.newTieredAccrualManifest("code-92", "name-889");
        try {
            item.moveTo(TieredAccrualManifestStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredAccrualManifestStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TieredAccrualManifest item = TieredAccrualManifests.newTieredAccrualManifest("code-92", "name-889");
        item.setStatus(TieredAccrualManifestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredAccrualManifestStatus.DRAFT), "move");
    }
}
