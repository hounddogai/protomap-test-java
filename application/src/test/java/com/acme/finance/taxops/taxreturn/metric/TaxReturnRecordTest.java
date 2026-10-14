package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnRecordTest {
    @Test
    void startsInNew() {
        TaxReturnRecord item = TaxReturnRecords.newTaxReturnRecord("code-730", "label-219");
        assertEquals(TaxReturnRecordStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        TaxReturnRecord item = TaxReturnRecords.newTaxReturnRecord("code-730", "label-219");
        try {
            item.moveTo(TaxReturnRecordStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnRecordStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TaxReturnRecord item = TaxReturnRecords.newTaxReturnRecord("code-730", "label-219");
        item.setStatus(TaxReturnRecordStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnRecordStatus.NEW), "move");
    }
}
