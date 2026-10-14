package com.acme.finance.taxops.filing.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAdjustmentTest {
    @Test
    void startsInIdle() {
        FilingAdjustment item = FilingAdjustments.newFilingAdjustment("code-4", "name-69");
        assertEquals(FilingAdjustmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        FilingAdjustment item = FilingAdjustments.newFilingAdjustment("code-4", "name-69");
        try {
            item.moveTo(FilingAdjustmentStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingAdjustmentStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FilingAdjustment item = FilingAdjustments.newFilingAdjustment("code-4", "name-69");
        item.setStatus(FilingAdjustmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingAdjustmentStatus.IDLE), "move");
    }
}
