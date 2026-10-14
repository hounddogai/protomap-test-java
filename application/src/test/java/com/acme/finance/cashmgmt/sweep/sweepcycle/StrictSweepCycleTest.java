package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictSweepCycleTest {
    @Test
    void startsInOpen() {
        StrictSweepCycle item = StrictSweepCycles.newStrictSweepCycle("code-967", "title-871");
        assertEquals(StrictSweepCycleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        StrictSweepCycle item = StrictSweepCycles.newStrictSweepCycle("code-967", "title-871");
        try {
            item.moveTo(StrictSweepCycleStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictSweepCycleStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StrictSweepCycle item = StrictSweepCycles.newStrictSweepCycle("code-967", "title-871");
        item.setStatus(StrictSweepCycleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictSweepCycleStatus.OPEN), "move");
    }
}
