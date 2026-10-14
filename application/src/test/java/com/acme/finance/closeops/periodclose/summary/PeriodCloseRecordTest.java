package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseRecordTest {
    @Test
    void startsInNew() {
        PeriodCloseRecord item = PeriodCloseRecords.newPeriodCloseRecord("code-628", "label-635");
        assertEquals(PeriodCloseRecordStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PeriodCloseRecord item = PeriodCloseRecords.newPeriodCloseRecord("code-628", "label-635");
        try {
            item.moveTo(PeriodCloseRecordStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseRecordStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PeriodCloseRecord item = PeriodCloseRecords.newPeriodCloseRecord("code-628", "label-635");
        item.setStatus(PeriodCloseRecordStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseRecordStatus.NEW), "move");
    }
}
