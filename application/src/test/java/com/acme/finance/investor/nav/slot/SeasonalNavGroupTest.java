package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalNavGroupTest {
    @Test
    void startsInIdle() {
        SeasonalNavGroup item = SeasonalNavGroups.newSeasonalNavGroup("code-608", "title-834");
        assertEquals(SeasonalNavGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        SeasonalNavGroup item = SeasonalNavGroups.newSeasonalNavGroup("code-608", "title-834");
        try {
            item.moveTo(SeasonalNavGroupStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalNavGroupStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalNavGroup item = SeasonalNavGroups.newSeasonalNavGroup("code-608", "title-834");
        item.setStatus(SeasonalNavGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalNavGroupStatus.IDLE), "move");
    }
}
