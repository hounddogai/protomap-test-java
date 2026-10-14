package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavEntryTest {
    @Test
    void startsInOpen() {
        NavEntry item = NavEntries.newNavEntry("code-472", "title-540");
        assertEquals(NavEntryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        NavEntry item = NavEntries.newNavEntry("code-472", "title-540");
        try {
            item.moveTo(NavEntryStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavEntryStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        NavEntry item = NavEntries.newNavEntry("code-472", "title-540");
        item.setStatus(NavEntryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavEntryStatus.OPEN), "move");
    }
}
