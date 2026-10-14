package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusAdjustmentTest {
    @Test
    void startsInIdle() {
        NexusAdjustment item = NexusAdjustments.newNexusAdjustment("code-824", "label-624");
        assertEquals(NexusAdjustmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        NexusAdjustment item = NexusAdjustments.newNexusAdjustment("code-824", "label-624");
        try {
            item.moveTo(NexusAdjustmentStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusAdjustmentStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        NexusAdjustment item = NexusAdjustments.newNexusAdjustment("code-824", "label-624");
        item.setStatus(NexusAdjustmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusAdjustmentStatus.IDLE), "move");
    }
}
