package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAllocationManifestTest {
    @Test
    void startsInPlanned() {
        StrictAllocationManifest item = StrictAllocationManifests.newStrictAllocationManifest("code-57", "label-154");
        assertEquals(StrictAllocationManifestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        StrictAllocationManifest item = StrictAllocationManifests.newStrictAllocationManifest("code-57", "label-154");
        try {
            item.moveTo(StrictAllocationManifestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictAllocationManifestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StrictAllocationManifest item = StrictAllocationManifests.newStrictAllocationManifest("code-57", "label-154");
        item.setStatus(StrictAllocationManifestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictAllocationManifestStatus.PLANNED), "move");
    }
}
