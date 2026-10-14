package com.acme.finance.closeops.periodclose.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseSlotTest {
    @Test
    void startsInRequested() {
        PeriodCloseSlot item = PeriodCloseSlots.newPeriodCloseSlot("code-925", "name-740");
        assertEquals(PeriodCloseSlotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PeriodCloseSlot item = PeriodCloseSlots.newPeriodCloseSlot("code-925", "name-740");
        try {
            item.moveTo(PeriodCloseSlotStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseSlotStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PeriodCloseSlot item = PeriodCloseSlots.newPeriodCloseSlot("code-925", "name-740");
        item.setStatus(PeriodCloseSlotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseSlotStatus.REQUESTED), "move");
    }
}
