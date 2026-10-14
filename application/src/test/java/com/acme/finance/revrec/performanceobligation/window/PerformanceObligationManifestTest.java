package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationManifestTest {
    @Test
    void startsInProposed() {
        PerformanceObligationManifest item = PerformanceObligationManifests.newPerformanceObligationManifest("code-358", "name-256");
        assertEquals(PerformanceObligationManifestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PerformanceObligationManifest item = PerformanceObligationManifests.newPerformanceObligationManifest("code-358", "name-256");
        try {
            item.moveTo(PerformanceObligationManifestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationManifestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PerformanceObligationManifest item = PerformanceObligationManifests.newPerformanceObligationManifest("code-358", "name-256");
        item.setStatus(PerformanceObligationManifestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationManifestStatus.PROPOSED), "move");
    }
}
