package com.acme.finance.leasing.remeasurement.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementSlotTest {
    @Test
    void startsInIdle() {
        RemeasurementSlot item = RemeasurementSlots.newRemeasurementSlot("code-191", "name-617");
        assertEquals(RemeasurementSlotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        RemeasurementSlot item = RemeasurementSlots.newRemeasurementSlot("code-191", "name-617");
        try {
            item.moveTo(RemeasurementSlotStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementSlotStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RemeasurementSlot item = RemeasurementSlots.newRemeasurementSlot("code-191", "name-617");
        item.setStatus(RemeasurementSlotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementSlotStatus.IDLE), "move");
    }
}
