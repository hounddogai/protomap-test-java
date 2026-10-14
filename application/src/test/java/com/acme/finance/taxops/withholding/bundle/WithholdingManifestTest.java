package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingManifestTest {
    @Test
    void startsInNew() {
        WithholdingManifest item = WithholdingManifests.newWithholdingManifest("code-802", "title-284");
        assertEquals(WithholdingManifestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        WithholdingManifest item = WithholdingManifests.newWithholdingManifest("code-802", "title-284");
        try {
            item.moveTo(WithholdingManifestStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingManifestStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WithholdingManifest item = WithholdingManifests.newWithholdingManifest("code-802", "title-284");
        item.setStatus(WithholdingManifestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingManifestStatus.NEW), "move");
    }
}
