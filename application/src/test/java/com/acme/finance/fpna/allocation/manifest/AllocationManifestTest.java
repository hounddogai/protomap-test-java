package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationManifestTest {
    @Test
    void startsInPlanned() {
        AllocationManifest item = AllocationManifests.newAllocationManifest("code-538", "name-983");
        assertEquals(AllocationManifestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AllocationManifest item = AllocationManifests.newAllocationManifest("code-538", "name-983");
        try {
            item.moveTo(AllocationManifestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationManifestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AllocationManifest item = AllocationManifests.newAllocationManifest("code-538", "name-983");
        item.setStatus(AllocationManifestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationManifestStatus.PLANNED), "move");
    }
}
