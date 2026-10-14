package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCovenantRecordTest {
    @Test
    void startsInPlanned() {
        ManualCovenantRecord item = ManualCovenantRecords.newManualCovenantRecord("code-34", "title-601");
        assertEquals(ManualCovenantRecordStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        ManualCovenantRecord item = ManualCovenantRecords.newManualCovenantRecord("code-34", "title-601");
        try {
            item.moveTo(ManualCovenantRecordStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualCovenantRecordStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ManualCovenantRecord item = ManualCovenantRecords.newManualCovenantRecord("code-34", "title-601");
        item.setStatus(ManualCovenantRecordStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualCovenantRecordStatus.PLANNED), "move");
    }
}
