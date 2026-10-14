package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceAdjustmentTest {
    @Test
    void startsInRequested() {
        StandalonePriceAdjustment item = StandalonePriceAdjustments.newStandalonePriceAdjustment("code-255", "label-211");
        assertEquals(StandalonePriceAdjustmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        StandalonePriceAdjustment item = StandalonePriceAdjustments.newStandalonePriceAdjustment("code-255", "label-211");
        try {
            item.moveTo(StandalonePriceAdjustmentStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceAdjustmentStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StandalonePriceAdjustment item = StandalonePriceAdjustments.newStandalonePriceAdjustment("code-255", "label-211");
        item.setStatus(StandalonePriceAdjustmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceAdjustmentStatus.REQUESTED), "move");
    }
}
