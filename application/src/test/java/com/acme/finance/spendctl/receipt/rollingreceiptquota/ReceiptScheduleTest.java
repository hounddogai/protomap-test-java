package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptScheduleTest {
    @Test
    void startsInIdle() {
        ReceiptSchedule item = ReceiptSchedules.newReceiptSchedule("code-917", "name-441");
        assertEquals(ReceiptScheduleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ReceiptSchedule item = ReceiptSchedules.newReceiptSchedule("code-917", "name-441");
        try {
            item.moveTo(ReceiptScheduleStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptScheduleStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ReceiptSchedule item = ReceiptSchedules.newReceiptSchedule("code-917", "name-441");
        item.setStatus(ReceiptScheduleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptScheduleStatus.IDLE), "move");
    }
}
