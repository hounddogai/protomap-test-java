package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientTaxReturnDraftTest {
    @Test
    void startsInPlanned() {
        LenientTaxReturnDraft item = LenientTaxReturnDrafts.newLenientTaxReturnDraft("code-195", "label-796");
        assertEquals(LenientTaxReturnDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        LenientTaxReturnDraft item = LenientTaxReturnDrafts.newLenientTaxReturnDraft("code-195", "label-796");
        try {
            item.moveTo(LenientTaxReturnDraftStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientTaxReturnDraftStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LenientTaxReturnDraft item = LenientTaxReturnDrafts.newLenientTaxReturnDraft("code-195", "label-796");
        item.setStatus(LenientTaxReturnDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientTaxReturnDraftStatus.PLANNED), "move");
    }
}
