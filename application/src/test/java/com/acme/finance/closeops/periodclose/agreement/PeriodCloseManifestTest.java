package com.acme.finance.closeops.periodclose.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseManifestTest {
    @Test
    void startsInDraft() {
        PeriodCloseManifest item = PeriodCloseManifests.newPeriodCloseManifest("code-955", "title-217");
        assertEquals(PeriodCloseManifestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        PeriodCloseManifest item = PeriodCloseManifests.newPeriodCloseManifest("code-955", "title-217");
        try {
            item.moveTo(PeriodCloseManifestStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseManifestStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PeriodCloseManifest item = PeriodCloseManifests.newPeriodCloseManifest("code-955", "title-217");
        item.setStatus(PeriodCloseManifestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseManifestStatus.DRAFT), "move");
    }
}
