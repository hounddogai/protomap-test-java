package com.acme.finance.closeops.periodclose.closeallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPeriodCloseRecordTest {
    @Test
    void startsInProposed() {
        ScheduledPeriodCloseRecord item = ScheduledPeriodCloseRecords.newScheduledPeriodCloseRecord("code-628", "label-44");
        assertEquals(ScheduledPeriodCloseRecordStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScheduledPeriodCloseRecord item = ScheduledPeriodCloseRecords.newScheduledPeriodCloseRecord("code-628", "label-44");
        try {
            item.moveTo(ScheduledPeriodCloseRecordStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledPeriodCloseRecordStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledPeriodCloseRecord item = ScheduledPeriodCloseRecords.newScheduledPeriodCloseRecord("code-628", "label-44");
        item.setStatus(ScheduledPeriodCloseRecordStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledPeriodCloseRecordStatus.PROPOSED), "move");
    }
}
