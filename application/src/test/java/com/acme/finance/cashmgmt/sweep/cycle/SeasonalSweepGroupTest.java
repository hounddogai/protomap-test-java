package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalSweepGroupTest {
    @Test
    void startsInDraft() {
        SeasonalSweepGroup item = SeasonalSweepGroups.newSeasonalSweepGroup("code-613", "name-360");
        assertEquals(SeasonalSweepGroupStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        SeasonalSweepGroup item = SeasonalSweepGroups.newSeasonalSweepGroup("code-613", "name-360");
        try {
            item.moveTo(SeasonalSweepGroupStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalSweepGroupStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SeasonalSweepGroup item = SeasonalSweepGroups.newSeasonalSweepGroup("code-613", "name-360");
        item.setStatus(SeasonalSweepGroupStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalSweepGroupStatus.DRAFT), "move");
    }
}
