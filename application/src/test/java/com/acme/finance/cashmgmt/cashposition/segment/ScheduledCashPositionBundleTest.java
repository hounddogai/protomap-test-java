package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCashPositionBundleTest {
    @Test
    void startsInPlanned() {
        ScheduledCashPositionBundle item = ScheduledCashPositionBundles.newScheduledCashPositionBundle("code-833", "title-492");
        assertEquals(ScheduledCashPositionBundleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        ScheduledCashPositionBundle item = ScheduledCashPositionBundles.newScheduledCashPositionBundle("code-833", "title-492");
        try {
            item.moveTo(ScheduledCashPositionBundleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledCashPositionBundleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledCashPositionBundle item = ScheduledCashPositionBundles.newScheduledCashPositionBundle("code-833", "title-492");
        item.setStatus(ScheduledCashPositionBundleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledCashPositionBundleStatus.PLANNED), "move");
    }
}
