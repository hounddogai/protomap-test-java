package com.acme.finance.closeops.elimination.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackEliminationManifestTest {
    @Test
    void startsInCreated() {
        FallbackEliminationManifest item = FallbackEliminationManifests.newFallbackEliminationManifest("code-639", "name-150");
        assertEquals(FallbackEliminationManifestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        FallbackEliminationManifest item = FallbackEliminationManifests.newFallbackEliminationManifest("code-639", "name-150");
        try {
            item.moveTo(FallbackEliminationManifestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackEliminationManifestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FallbackEliminationManifest item = FallbackEliminationManifests.newFallbackEliminationManifest("code-639", "name-150");
        item.setStatus(FallbackEliminationManifestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackEliminationManifestStatus.CREATED), "move");
    }
}
