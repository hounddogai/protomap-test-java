package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureSlotTest {
    @Test
    void startsInIdle() {
        ExposureSlot item = ExposureSlots.newExposureSlot("code-179", "label-539");
        assertEquals(ExposureSlotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ExposureSlot item = ExposureSlots.newExposureSlot("code-179", "label-539");
        try {
            item.moveTo(ExposureSlotStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureSlotStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ExposureSlot item = ExposureSlots.newExposureSlot("code-179", "label-539");
        item.setStatus(ExposureSlotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureSlotStatus.IDLE), "move");
    }
}
