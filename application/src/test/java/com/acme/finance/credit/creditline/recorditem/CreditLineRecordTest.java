package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineRecordTest {
    @Test
    void startsInRequested() {
        CreditLineRecord item = CreditLineRecords.newCreditLineRecord("code-990", "name-779");
        assertEquals(CreditLineRecordStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CreditLineRecord item = CreditLineRecords.newCreditLineRecord("code-990", "name-779");
        try {
            item.moveTo(CreditLineRecordStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineRecordStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CreditLineRecord item = CreditLineRecords.newCreditLineRecord("code-990", "name-779");
        item.setStatus(CreditLineRecordStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineRecordStatus.REQUESTED), "move");
    }
}
