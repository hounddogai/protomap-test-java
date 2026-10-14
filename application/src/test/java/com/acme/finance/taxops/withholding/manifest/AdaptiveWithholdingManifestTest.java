package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveWithholdingManifestTest {
    @Test
    void startsInDraft() {
        AdaptiveWithholdingManifest item = AdaptiveWithholdingManifests.newAdaptiveWithholdingManifest("code-800", "title-738");
        assertEquals(AdaptiveWithholdingManifestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        AdaptiveWithholdingManifest item = AdaptiveWithholdingManifests.newAdaptiveWithholdingManifest("code-800", "title-738");
        try {
            item.moveTo(AdaptiveWithholdingManifestStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveWithholdingManifestStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AdaptiveWithholdingManifest item = AdaptiveWithholdingManifests.newAdaptiveWithholdingManifest("code-800", "title-738");
        item.setStatus(AdaptiveWithholdingManifestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveWithholdingManifestStatus.DRAFT), "move");
    }
}
