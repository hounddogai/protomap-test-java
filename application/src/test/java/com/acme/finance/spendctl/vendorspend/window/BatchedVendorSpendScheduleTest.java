package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedVendorSpendScheduleTest {
    @Test
    void startsInPlanned() {
        BatchedVendorSpendSchedule item = BatchedVendorSpendSchedules.newBatchedVendorSpendSchedule("code-320", "name-193");
        assertEquals(BatchedVendorSpendScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        BatchedVendorSpendSchedule item = BatchedVendorSpendSchedules.newBatchedVendorSpendSchedule("code-320", "name-193");
        try {
            item.moveTo(BatchedVendorSpendScheduleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedVendorSpendScheduleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedVendorSpendSchedule item = BatchedVendorSpendSchedules.newBatchedVendorSpendSchedule("code-320", "name-193");
        item.setStatus(BatchedVendorSpendScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedVendorSpendScheduleStatus.PLANNED), "move");
    }
}
