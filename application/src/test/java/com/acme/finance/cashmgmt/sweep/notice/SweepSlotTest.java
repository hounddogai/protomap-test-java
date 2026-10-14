package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepSlotTest {
    @Test
    void startsInCreated() {
        SweepSlot item = SweepSlots.newSweepSlot("code-17", "name-722");
        assertEquals(SweepSlotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        SweepSlot item = SweepSlots.newSweepSlot("code-17", "name-722");
        try {
            item.moveTo(SweepSlotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepSlotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SweepSlot item = SweepSlots.newSweepSlot("code-17", "name-722");
        item.setStatus(SweepSlotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepSlotStatus.CREATED), "move");
    }
}
