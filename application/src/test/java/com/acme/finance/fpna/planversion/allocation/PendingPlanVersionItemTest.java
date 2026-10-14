package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPlanVersionItemTest {
    @Test
    void startsInIdle() {
        PendingPlanVersionItem item = PendingPlanVersionItems.newPendingPlanVersionItem("code-326", "title-697");
        assertEquals(PendingPlanVersionItemStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PendingPlanVersionItem item = PendingPlanVersionItems.newPendingPlanVersionItem("code-326", "title-697");
        try {
            item.moveTo(PendingPlanVersionItemStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingPlanVersionItemStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PendingPlanVersionItem item = PendingPlanVersionItems.newPendingPlanVersionItem("code-326", "title-697");
        item.setStatus(PendingPlanVersionItemStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingPlanVersionItemStatus.IDLE), "move");
    }
}
