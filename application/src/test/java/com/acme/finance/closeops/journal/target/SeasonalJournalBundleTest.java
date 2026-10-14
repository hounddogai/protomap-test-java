package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalJournalBundleTest {
    @Test
    void startsInIdle() {
        SeasonalJournalBundle item = SeasonalJournalBundles.newSeasonalJournalBundle("code-212", "title-177");
        assertEquals(SeasonalJournalBundleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        SeasonalJournalBundle item = SeasonalJournalBundles.newSeasonalJournalBundle("code-212", "title-177");
        try {
            item.moveTo(SeasonalJournalBundleStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalJournalBundleStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalJournalBundle item = SeasonalJournalBundles.newSeasonalJournalBundle("code-212", "title-177");
        item.setStatus(SeasonalJournalBundleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalJournalBundleStatus.IDLE), "move");
    }
}
