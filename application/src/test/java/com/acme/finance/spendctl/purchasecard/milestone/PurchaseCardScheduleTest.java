package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardScheduleTest {
    @Test
    void startsInCreated() {
        PurchaseCardSchedule item = PurchaseCardSchedules.newPurchaseCardSchedule("code-303", "title-17");
        assertEquals(PurchaseCardScheduleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PurchaseCardSchedule item = PurchaseCardSchedules.newPurchaseCardSchedule("code-303", "title-17");
        try {
            item.moveTo(PurchaseCardScheduleStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardScheduleStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PurchaseCardSchedule item = PurchaseCardSchedules.newPurchaseCardSchedule("code-303", "title-17");
        item.setStatus(PurchaseCardScheduleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardScheduleStatus.CREATED), "move");
    }
}
