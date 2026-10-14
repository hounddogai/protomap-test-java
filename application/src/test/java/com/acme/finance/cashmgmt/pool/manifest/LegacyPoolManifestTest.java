package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPoolManifestTest {
    @Test
    void startsInProposed() {
        LegacyPoolManifest item = LegacyPoolManifests.newLegacyPoolManifest("code-142", "label-614");
        assertEquals(LegacyPoolManifestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LegacyPoolManifest item = LegacyPoolManifests.newLegacyPoolManifest("code-142", "label-614");
        try {
            item.moveTo(LegacyPoolManifestStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyPoolManifestStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LegacyPoolManifest item = LegacyPoolManifests.newLegacyPoolManifest("code-142", "label-614");
        item.setStatus(LegacyPoolManifestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyPoolManifestStatus.PROPOSED), "move");
    }
}
