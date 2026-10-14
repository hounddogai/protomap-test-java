package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingRecordTest {
    @Test
    void startsInNew() {
        FilingRecord item = FilingRecords.newFilingRecord("code-844", "label-739");
        assertEquals(FilingRecordStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        FilingRecord item = FilingRecords.newFilingRecord("code-844", "label-739");
        try {
            item.moveTo(FilingRecordStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingRecordStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FilingRecord item = FilingRecords.newFilingRecord("code-844", "label-739");
        item.setStatus(FilingRecordStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingRecordStatus.NEW), "move");
    }
}
