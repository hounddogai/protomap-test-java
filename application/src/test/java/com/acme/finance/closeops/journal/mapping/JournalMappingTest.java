package com.acme.finance.closeops.journal.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalMappingTest {
    @Test
    void startsInIdle() {
        JournalMapping item = JournalMappings.newJournalMapping("code-491", "title-277");
        assertEquals(JournalMappingStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        JournalMapping item = JournalMappings.newJournalMapping("code-491", "title-277");
        try {
            item.moveTo(JournalMappingStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalMappingStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        JournalMapping item = JournalMappings.newJournalMapping("code-491", "title-277");
        item.setStatus(JournalMappingStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalMappingStatus.IDLE), "move");
    }
}
