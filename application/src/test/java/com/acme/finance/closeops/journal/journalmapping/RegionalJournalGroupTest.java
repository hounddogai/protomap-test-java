package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalJournalGroupTest {
    @Test
    void startsInIdle() {
        RegionalJournalGroup item = RegionalJournalGroups.newRegionalJournalGroup("code-806", "label-438");
        assertEquals(RegionalJournalGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RegionalJournalGroup item = RegionalJournalGroups.newRegionalJournalGroup("code-806", "label-438");
        try {
            item.moveTo(RegionalJournalGroupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalJournalGroupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RegionalJournalGroup item = RegionalJournalGroups.newRegionalJournalGroup("code-806", "label-438");
        item.setStatus(RegionalJournalGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalJournalGroupStatus.IDLE), "move");
    }
}
