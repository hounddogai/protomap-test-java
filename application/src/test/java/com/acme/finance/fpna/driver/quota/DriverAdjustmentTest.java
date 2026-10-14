package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverAdjustmentTest {
    @Test
    void startsInNew() {
        DriverAdjustment item = DriverAdjustments.newDriverAdjustment("code-82", "title-128");
        assertEquals(DriverAdjustmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        DriverAdjustment item = DriverAdjustments.newDriverAdjustment("code-82", "title-128");
        try {
            item.moveTo(DriverAdjustmentStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverAdjustmentStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DriverAdjustment item = DriverAdjustments.newDriverAdjustment("code-82", "title-128");
        item.setStatus(DriverAdjustmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverAdjustmentStatus.NEW), "move");
    }
}
