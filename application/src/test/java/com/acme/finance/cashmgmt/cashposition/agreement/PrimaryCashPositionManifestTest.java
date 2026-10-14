package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCashPositionManifestTest {
    @Test
    void startsInDraft() {
        PrimaryCashPositionManifest item = PrimaryCashPositionManifests.newPrimaryCashPositionManifest("code-796", "name-934");
        assertEquals(PrimaryCashPositionManifestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PrimaryCashPositionManifest item = PrimaryCashPositionManifests.newPrimaryCashPositionManifest("code-796", "name-934");
        try {
            item.moveTo(PrimaryCashPositionManifestStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryCashPositionManifestStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PrimaryCashPositionManifest item = PrimaryCashPositionManifests.newPrimaryCashPositionManifest("code-796", "name-934");
        item.setStatus(PrimaryCashPositionManifestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryCashPositionManifestStatus.DRAFT), "move");
    }
}
