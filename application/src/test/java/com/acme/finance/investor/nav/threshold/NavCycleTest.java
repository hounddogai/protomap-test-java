package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavCycleTest {
    @Test
    void startsInOpen() {
        NavCycle item = NavCycles.newNavCycle("code-922", "name-924");
        assertEquals(NavCycleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        NavCycle item = NavCycles.newNavCycle("code-922", "name-924");
        try {
            item.moveTo(NavCycleStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavCycleStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        NavCycle item = NavCycles.newNavCycle("code-922", "name-924");
        item.setStatus(NavCycleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavCycleStatus.OPEN), "move");
    }
}
