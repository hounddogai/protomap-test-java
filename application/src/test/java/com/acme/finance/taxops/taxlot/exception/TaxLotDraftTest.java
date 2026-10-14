package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotDraftTest {
    @Test
    void startsInIdle() {
        TaxLotDraft item = TaxLotDrafts.newTaxLotDraft("code-769", "name-912");
        assertEquals(TaxLotDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        TaxLotDraft item = TaxLotDrafts.newTaxLotDraft("code-769", "name-912");
        try {
            item.moveTo(TaxLotDraftStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotDraftStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TaxLotDraft item = TaxLotDrafts.newTaxLotDraft("code-769", "name-912");
        item.setStatus(TaxLotDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotDraftStatus.IDLE), "move");
    }
}
