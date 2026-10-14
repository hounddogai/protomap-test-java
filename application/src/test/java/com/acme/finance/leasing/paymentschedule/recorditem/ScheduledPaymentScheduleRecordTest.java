package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleRecordTest {
    @Test
    void startsInOpen() {
        ScheduledPaymentScheduleRecord item = ScheduledPaymentScheduleRecords.newScheduledPaymentScheduleRecord("code-563", "label-392");
        assertEquals(ScheduledPaymentScheduleRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ScheduledPaymentScheduleRecord item = ScheduledPaymentScheduleRecords.newScheduledPaymentScheduleRecord("code-563", "label-392");
        try {
            item.moveTo(ScheduledPaymentScheduleRecordStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledPaymentScheduleRecordStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ScheduledPaymentScheduleRecord item = ScheduledPaymentScheduleRecords.newScheduledPaymentScheduleRecord("code-563", "label-392");
        item.setStatus(ScheduledPaymentScheduleRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledPaymentScheduleRecordStatus.OPEN), "move");
    }
}
