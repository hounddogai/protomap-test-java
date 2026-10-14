package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultFilingManifestTest {
    @Test
    void startsInIdle() {
        DefaultFilingManifest item = DefaultFilingManifests.newDefaultFilingManifest("code-901", "name-890");
        assertEquals(DefaultFilingManifestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        DefaultFilingManifest item = DefaultFilingManifests.newDefaultFilingManifest("code-901", "name-890");
        try {
            item.moveTo(DefaultFilingManifestStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultFilingManifestStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DefaultFilingManifest item = DefaultFilingManifests.newDefaultFilingManifest("code-901", "name-890");
        item.setStatus(DefaultFilingManifestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultFilingManifestStatus.IDLE), "move");
    }
}
