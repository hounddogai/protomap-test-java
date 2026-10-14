package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantManifestTest {
    @Test
    void startsInNew() {
        CovenantManifest item = CovenantManifests.newCovenantManifest("code-922", "name-191");
        assertEquals(CovenantManifestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CovenantManifest item = CovenantManifests.newCovenantManifest("code-922", "name-191");
        try {
            item.moveTo(CovenantManifestStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantManifestStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CovenantManifest item = CovenantManifests.newCovenantManifest("code-922", "name-191");
        item.setStatus(CovenantManifestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantManifestStatus.NEW), "move");
    }
}
