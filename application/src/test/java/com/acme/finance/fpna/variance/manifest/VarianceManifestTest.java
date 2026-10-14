package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceManifestTest {
    @Test
    void startsInIdle() {
        VarianceManifest item = VarianceManifests.newVarianceManifest("code-241", "label-851");
        assertEquals(VarianceManifestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        VarianceManifest item = VarianceManifests.newVarianceManifest("code-241", "label-851");
        try {
            item.moveTo(VarianceManifestStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceManifestStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        VarianceManifest item = VarianceManifests.newVarianceManifest("code-241", "label-851");
        item.setStatus(VarianceManifestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceManifestStatus.IDLE), "move");
    }
}
