package com.acme.finance.investor.distribution.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDistributionManifestTest {
    @Test
    void startsInIdle() {
        PendingDistributionManifest item = PendingDistributionManifests.newPendingDistributionManifest("code-17", "title-694");
        assertEquals(PendingDistributionManifestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PendingDistributionManifest item = PendingDistributionManifests.newPendingDistributionManifest("code-17", "title-694");
        try {
            item.moveTo(PendingDistributionManifestStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingDistributionManifestStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PendingDistributionManifest item = PendingDistributionManifests.newPendingDistributionManifest("code-17", "title-694");
        item.setStatus(PendingDistributionManifestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingDistributionManifestStatus.IDLE), "move");
    }
}
