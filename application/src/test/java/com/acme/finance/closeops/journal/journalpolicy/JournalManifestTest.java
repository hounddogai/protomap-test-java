package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalManifestTest {
    @Test
    void startsInOpen() {
        JournalManifest item = JournalManifests.newJournalManifest("code-531", "name-350");
        assertEquals(JournalManifestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        JournalManifest item = JournalManifests.newJournalManifest("code-531", "name-350");
        try {
            item.moveTo(JournalManifestStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalManifestStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        JournalManifest item = JournalManifests.newJournalManifest("code-531", "name-350");
        item.setStatus(JournalManifestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalManifestStatus.OPEN), "move");
    }
}
