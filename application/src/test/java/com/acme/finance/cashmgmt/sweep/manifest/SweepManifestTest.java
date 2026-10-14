package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepManifestTest {
    @Test
    void startsInDraft() {
        SweepManifest item = SweepManifests.newSweepManifest("code-448", "title-895");
        assertEquals(SweepManifestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        SweepManifest item = SweepManifests.newSweepManifest("code-448", "title-895");
        try {
            item.moveTo(SweepManifestStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepManifestStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SweepManifest item = SweepManifests.newSweepManifest("code-448", "title-895");
        item.setStatus(SweepManifestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepManifestStatus.DRAFT), "move");
    }
}
