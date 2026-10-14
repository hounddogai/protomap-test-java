package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveTaxLotDraftTest {
    @Test
    void startsInCreated() {
        AdaptiveTaxLotDraft item = AdaptiveTaxLotDrafts.newAdaptiveTaxLotDraft("code-767", "title-957");
        assertEquals(AdaptiveTaxLotDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AdaptiveTaxLotDraft item = AdaptiveTaxLotDrafts.newAdaptiveTaxLotDraft("code-767", "title-957");
        try {
            item.moveTo(AdaptiveTaxLotDraftStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveTaxLotDraftStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveTaxLotDraft item = AdaptiveTaxLotDrafts.newAdaptiveTaxLotDraft("code-767", "title-957");
        item.setStatus(AdaptiveTaxLotDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveTaxLotDraftStatus.CREATED), "move");
    }
}
