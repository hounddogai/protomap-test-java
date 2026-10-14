package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPurchaseCardScheduleTest {
    @Test
    void startsInNew() {
        StrictPurchaseCardSchedule item = StrictPurchaseCardSchedules.newStrictPurchaseCardSchedule("code-803", "title-635");
        assertEquals(StrictPurchaseCardScheduleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        StrictPurchaseCardSchedule item = StrictPurchaseCardSchedules.newStrictPurchaseCardSchedule("code-803", "title-635");
        try {
            item.moveTo(StrictPurchaseCardScheduleStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPurchaseCardScheduleStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictPurchaseCardSchedule item = StrictPurchaseCardSchedules.newStrictPurchaseCardSchedule("code-803", "title-635");
        item.setStatus(StrictPurchaseCardScheduleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPurchaseCardScheduleStatus.NEW), "move");
    }
}
