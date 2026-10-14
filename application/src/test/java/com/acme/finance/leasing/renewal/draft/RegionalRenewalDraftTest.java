package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalRenewalDraftTest {
    @Test
    void startsInDraft() {
        RegionalRenewalDraft item = RegionalRenewalDrafts.newRegionalRenewalDraft("code-442", "label-664");
        assertEquals(RegionalRenewalDraftStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RegionalRenewalDraft item = RegionalRenewalDrafts.newRegionalRenewalDraft("code-442", "label-664");
        try {
            item.moveTo(RegionalRenewalDraftStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalRenewalDraftStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalRenewalDraft item = RegionalRenewalDrafts.newRegionalRenewalDraft("code-442", "label-664");
        item.setStatus(RegionalRenewalDraftStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalRenewalDraftStatus.DRAFT), "move");
    }
}
