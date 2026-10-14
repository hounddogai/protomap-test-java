package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultPurchaseCardScheduleTest {
    @Test
    void startsInNew() {
        DefaultPurchaseCardSchedule item = DefaultPurchaseCardSchedules.newDefaultPurchaseCardSchedule("code-335", "label-793");
        assertEquals(DefaultPurchaseCardScheduleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        DefaultPurchaseCardSchedule item = DefaultPurchaseCardSchedules.newDefaultPurchaseCardSchedule("code-335", "label-793");
        try {
            item.moveTo(DefaultPurchaseCardScheduleStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultPurchaseCardScheduleStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DefaultPurchaseCardSchedule item = DefaultPurchaseCardSchedules.newDefaultPurchaseCardSchedule("code-335", "label-793");
        item.setStatus(DefaultPurchaseCardScheduleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultPurchaseCardScheduleStatus.NEW), "move");
    }
}
