package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnDraftTest {
    @Test
    void startsInPlanned() {
        TaxReturnDraft item = TaxReturnDrafts.newTaxReturnDraft("code-456", "title-79");
        assertEquals(TaxReturnDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        TaxReturnDraft item = TaxReturnDrafts.newTaxReturnDraft("code-456", "title-79");
        try {
            item.moveTo(TaxReturnDraftStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnDraftStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TaxReturnDraft item = TaxReturnDrafts.newTaxReturnDraft("code-456", "title-79");
        item.setStatus(TaxReturnDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnDraftStatus.PLANNED), "move");
    }
}
