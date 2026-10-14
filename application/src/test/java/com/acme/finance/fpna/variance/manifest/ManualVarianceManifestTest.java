package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualVarianceManifestTest {
    @Test
    void startsInPlanned() {
        ManualVarianceManifest item = ManualVarianceManifests.newManualVarianceManifest("code-420", "name-519");
        assertEquals(ManualVarianceManifestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        ManualVarianceManifest item = ManualVarianceManifests.newManualVarianceManifest("code-420", "name-519");
        try {
            item.moveTo(ManualVarianceManifestStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualVarianceManifestStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ManualVarianceManifest item = ManualVarianceManifests.newManualVarianceManifest("code-420", "name-519");
        item.setStatus(ManualVarianceManifestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualVarianceManifestStatus.PLANNED), "move");
    }
}
