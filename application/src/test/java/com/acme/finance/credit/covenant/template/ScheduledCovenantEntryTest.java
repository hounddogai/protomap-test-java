package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCovenantEntryTest {
    @Test
    void startsInProposed() {
        ScheduledCovenantEntry item = ScheduledCovenantEntries.newScheduledCovenantEntry("code-618", "title-597");
        assertEquals(ScheduledCovenantEntryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScheduledCovenantEntry item = ScheduledCovenantEntries.newScheduledCovenantEntry("code-618", "title-597");
        try {
            item.moveTo(ScheduledCovenantEntryStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledCovenantEntryStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledCovenantEntry item = ScheduledCovenantEntries.newScheduledCovenantEntry("code-618", "title-597");
        item.setStatus(ScheduledCovenantEntryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledCovenantEntryStatus.PROPOSED), "move");
    }
}
