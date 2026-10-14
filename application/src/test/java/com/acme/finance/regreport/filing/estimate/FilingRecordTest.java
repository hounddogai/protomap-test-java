package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingRecordTest {
    @Test
    void startsInNew() {
        FilingRecord item = FilingRecords.newFilingRecord("code-637", "title-186");
        assertEquals(FilingRecordStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        FilingRecord item = FilingRecords.newFilingRecord("code-637", "title-186");
        try {
            item.moveTo(FilingRecordStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingRecordStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FilingRecord item = FilingRecords.newFilingRecord("code-637", "title-186");
        item.setStatus(FilingRecordStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingRecordStatus.NEW), "move");
    }
}
