package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepGroupTest {
    @Test
    void startsInPlanned() {
        SweepGroup item = SweepGroups.newSweepGroup("code-440", "title-269");
        assertEquals(SweepGroupStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        SweepGroup item = SweepGroups.newSweepGroup("code-440", "title-269");
        try {
            item.moveTo(SweepGroupStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepGroupStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SweepGroup item = SweepGroups.newSweepGroup("code-440", "title-269");
        item.setStatus(SweepGroupStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepGroupStatus.PLANNED), "move");
    }
}
