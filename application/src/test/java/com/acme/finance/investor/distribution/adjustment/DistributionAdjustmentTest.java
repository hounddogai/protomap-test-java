package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionAdjustmentTest {
    @Test
    void startsInDraft() {
        DistributionAdjustment item = DistributionAdjustments.newDistributionAdjustment("code-22", "label-29");
        assertEquals(DistributionAdjustmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        DistributionAdjustment item = DistributionAdjustments.newDistributionAdjustment("code-22", "label-29");
        try {
            item.moveTo(DistributionAdjustmentStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionAdjustmentStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DistributionAdjustment item = DistributionAdjustments.newDistributionAdjustment("code-22", "label-29");
        item.setStatus(DistributionAdjustmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionAdjustmentStatus.DRAFT), "move");
    }
}
