package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualRecordTest {
    @Test
    void startsInOpen() {
        AccrualRecord item = AccrualRecords.newAccrualRecord("code-174", "title-947");
        assertEquals(AccrualRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        AccrualRecord item = AccrualRecords.newAccrualRecord("code-174", "title-947");
        try {
            item.moveTo(AccrualRecordStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualRecordStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AccrualRecord item = AccrualRecords.newAccrualRecord("code-174", "title-947");
        item.setStatus(AccrualRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualRecordStatus.OPEN), "move");
    }
}
