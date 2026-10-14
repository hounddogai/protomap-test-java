package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxLotDraftTest {
    @Test
    void startsInProposed() {
        PendingTaxLotDraft item = PendingTaxLotDrafts.newPendingTaxLotDraft("code-716", "name-717");
        assertEquals(PendingTaxLotDraftStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PendingTaxLotDraft item = PendingTaxLotDrafts.newPendingTaxLotDraft("code-716", "name-717");
        try {
            item.moveTo(PendingTaxLotDraftStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingTaxLotDraftStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingTaxLotDraft item = PendingTaxLotDrafts.newPendingTaxLotDraft("code-716", "name-717");
        item.setStatus(PendingTaxLotDraftStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingTaxLotDraftStatus.PROPOSED), "move");
    }
}
