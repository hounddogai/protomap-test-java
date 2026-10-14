package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxReturnRecordTest {
    @Test
    void startsInIdle() {
        PendingTaxReturnRecord item = PendingTaxReturnRecords.newPendingTaxReturnRecord("code-895", "title-675");
        assertEquals(PendingTaxReturnRecordStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PendingTaxReturnRecord item = PendingTaxReturnRecords.newPendingTaxReturnRecord("code-895", "title-675");
        try {
            item.moveTo(PendingTaxReturnRecordStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingTaxReturnRecordStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PendingTaxReturnRecord item = PendingTaxReturnRecords.newPendingTaxReturnRecord("code-895", "title-675");
        item.setStatus(PendingTaxReturnRecordStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingTaxReturnRecordStatus.IDLE), "move");
    }
}
