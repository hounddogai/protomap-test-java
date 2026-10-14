package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualManifestTest {
    @Test
    void startsInIdle() {
        AccrualManifest item = AccrualManifests.newAccrualManifest("code-78", "title-774");
        assertEquals(AccrualManifestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        AccrualManifest item = AccrualManifests.newAccrualManifest("code-78", "title-774");
        try {
            item.moveTo(AccrualManifestStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualManifestStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AccrualManifest item = AccrualManifests.newAccrualManifest("code-78", "title-774");
        item.setStatus(AccrualManifestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualManifestStatus.IDLE), "move");
    }
}
