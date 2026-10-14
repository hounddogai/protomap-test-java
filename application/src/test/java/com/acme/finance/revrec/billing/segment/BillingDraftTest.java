package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingDraftTest {
    @Test
    void startsInDraft() {
        BillingDraft item = BillingDrafts.newBillingDraft("code-667", "label-304");
        assertEquals(BillingDraftStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        BillingDraft item = BillingDrafts.newBillingDraft("code-667", "label-304");
        try {
            item.moveTo(BillingDraftStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingDraftStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BillingDraft item = BillingDrafts.newBillingDraft("code-667", "label-304");
        item.setStatus(BillingDraftStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingDraftStatus.DRAFT), "move");
    }
}
