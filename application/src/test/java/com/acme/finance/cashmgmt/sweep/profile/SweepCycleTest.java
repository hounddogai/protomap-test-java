package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepCycleTest {
    @Test
    void startsInRequested() {
        SweepCycle item = SweepCycles.newSweepCycle("code-363", "title-525");
        assertEquals(SweepCycleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        SweepCycle item = SweepCycles.newSweepCycle("code-363", "title-525");
        try {
            item.moveTo(SweepCycleStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepCycleStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SweepCycle item = SweepCycles.newSweepCycle("code-363", "title-525");
        item.setStatus(SweepCycleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepCycleStatus.REQUESTED), "move");
    }
}
