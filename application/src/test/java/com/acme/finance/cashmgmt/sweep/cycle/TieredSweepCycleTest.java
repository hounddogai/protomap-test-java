package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredSweepCycleTest {
    @Test
    void startsInDraft() {
        TieredSweepCycle item = TieredSweepCycles.newTieredSweepCycle("code-538", "name-750");
        assertEquals(TieredSweepCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        TieredSweepCycle item = TieredSweepCycles.newTieredSweepCycle("code-538", "name-750");
        try {
            item.moveTo(TieredSweepCycleStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredSweepCycleStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TieredSweepCycle item = TieredSweepCycles.newTieredSweepCycle("code-538", "name-750");
        item.setStatus(TieredSweepCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredSweepCycleStatus.DRAFT), "move");
    }
}
