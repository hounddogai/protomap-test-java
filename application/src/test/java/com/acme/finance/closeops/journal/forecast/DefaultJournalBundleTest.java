package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultJournalBundleTest {
    @Test
    void startsInOpen() {
        DefaultJournalBundle item = DefaultJournalBundles.newDefaultJournalBundle("code-206", "title-48");
        assertEquals(DefaultJournalBundleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        DefaultJournalBundle item = DefaultJournalBundles.newDefaultJournalBundle("code-206", "title-48");
        try {
            item.moveTo(DefaultJournalBundleStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultJournalBundleStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DefaultJournalBundle item = DefaultJournalBundles.newDefaultJournalBundle("code-206", "title-48");
        item.setStatus(DefaultJournalBundleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultJournalBundleStatus.OPEN), "move");
    }
}
