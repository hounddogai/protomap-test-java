package com.acme.finance.regreport.filing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingManifestTest {
    @Test
    void startsInOpen() {
        FilingManifest item = FilingManifests.newFilingManifest("code-630", "name-653");
        assertEquals(FilingManifestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        FilingManifest item = FilingManifests.newFilingManifest("code-630", "name-653");
        try {
            item.moveTo(FilingManifestStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingManifestStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FilingManifest item = FilingManifests.newFilingManifest("code-630", "name-653");
        item.setStatus(FilingManifestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingManifestStatus.OPEN), "move");
    }
}
