package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxLotDraftTest {
    @Test
    void startsInOpen() {
        DefaultTaxLotDraft item = DefaultTaxLotDrafts.newDefaultTaxLotDraft("code-36", "label-103");
        assertEquals(DefaultTaxLotDraftStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        DefaultTaxLotDraft item = DefaultTaxLotDrafts.newDefaultTaxLotDraft("code-36", "label-103");
        try {
            item.moveTo(DefaultTaxLotDraftStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultTaxLotDraftStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DefaultTaxLotDraft item = DefaultTaxLotDrafts.newDefaultTaxLotDraft("code-36", "label-103");
        item.setStatus(DefaultTaxLotDraftStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultTaxLotDraftStatus.OPEN), "move");
    }
}
