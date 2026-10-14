package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAllocationBaselineTest {
    @Test
    void startsInIdle() {
        LegacyAllocationBaseline item = LegacyAllocationBaselines.newLegacyAllocationBaseline("code-694", "name-6");
        assertEquals(LegacyAllocationBaselineStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        LegacyAllocationBaseline item = LegacyAllocationBaselines.newLegacyAllocationBaseline("code-694", "name-6");
        try {
            item.moveTo(LegacyAllocationBaselineStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyAllocationBaselineStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LegacyAllocationBaseline item = LegacyAllocationBaselines.newLegacyAllocationBaseline("code-694", "name-6");
        item.setStatus(LegacyAllocationBaselineStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyAllocationBaselineStatus.IDLE), "move");
    }
}
