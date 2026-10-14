package com.acme.finance.closeops.journal.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalJournalGroupTest {
    @Test
    void startsInRequested() {
        GlobalJournalGroup item = GlobalJournalGroups.newGlobalJournalGroup("code-437", "name-974");
        assertEquals(GlobalJournalGroupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        GlobalJournalGroup item = GlobalJournalGroups.newGlobalJournalGroup("code-437", "name-974");
        try {
            item.moveTo(GlobalJournalGroupStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalJournalGroupStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalJournalGroup item = GlobalJournalGroups.newGlobalJournalGroup("code-437", "name-974");
        item.setStatus(GlobalJournalGroupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalJournalGroupStatus.REQUESTED), "move");
    }
}
