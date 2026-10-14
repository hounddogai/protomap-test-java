package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledNavAdjustmentTest {
    @Test
    void startsInPlanned() {
        ScheduledNavAdjustment item = ScheduledNavAdjustments.newScheduledNavAdjustment("code-778", "title-780");
        assertEquals(ScheduledNavAdjustmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ScheduledNavAdjustment item = ScheduledNavAdjustments.newScheduledNavAdjustment("code-778", "title-780");
        try {
            item.moveTo(ScheduledNavAdjustmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledNavAdjustmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledNavAdjustment item = ScheduledNavAdjustments.newScheduledNavAdjustment("code-778", "title-780");
        item.setStatus(ScheduledNavAdjustmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledNavAdjustmentStatus.PLANNED), "move");
    }
}
