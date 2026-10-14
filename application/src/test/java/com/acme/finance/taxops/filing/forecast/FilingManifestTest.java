package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingManifestTest {
    @Test
    void startsInPlanned() {
        FilingManifest item = FilingManifests.newFilingManifest("code-99", "name-820");
        assertEquals(FilingManifestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        FilingManifest item = FilingManifests.newFilingManifest("code-99", "name-820");
        try {
            item.moveTo(FilingManifestStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingManifestStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FilingManifest item = FilingManifests.newFilingManifest("code-99", "name-820");
        item.setStatus(FilingManifestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingManifestStatus.PLANNED), "move");
    }
}
