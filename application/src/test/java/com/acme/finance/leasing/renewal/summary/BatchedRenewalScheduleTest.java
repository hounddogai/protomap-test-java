package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedRenewalScheduleTest {
    @Test
    void startsInNew() {
        BatchedRenewalSchedule item = BatchedRenewalSchedules.newBatchedRenewalSchedule("code-486", "name-838");
        assertEquals(BatchedRenewalScheduleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        BatchedRenewalSchedule item = BatchedRenewalSchedules.newBatchedRenewalSchedule("code-486", "name-838");
        try {
            item.moveTo(BatchedRenewalScheduleStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedRenewalScheduleStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BatchedRenewalSchedule item = BatchedRenewalSchedules.newBatchedRenewalSchedule("code-486", "name-838");
        item.setStatus(BatchedRenewalScheduleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedRenewalScheduleStatus.NEW), "move");
    }
}
