package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationAdjustmentTest {
    @Test
    void startsInIdle() {
        ConsolidationAdjustment item = ConsolidationAdjustments.newConsolidationAdjustment("code-159", "title-76");
        assertEquals(ConsolidationAdjustmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ConsolidationAdjustment item = ConsolidationAdjustments.newConsolidationAdjustment("code-159", "title-76");
        try {
            item.moveTo(ConsolidationAdjustmentStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationAdjustmentStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ConsolidationAdjustment item = ConsolidationAdjustments.newConsolidationAdjustment("code-159", "title-76");
        item.setStatus(ConsolidationAdjustmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationAdjustmentStatus.IDLE), "move");
    }
}
