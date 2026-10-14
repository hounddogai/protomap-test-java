package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryBillingDraftTest {
    @Test
    void startsInDraft() {
        PrimaryBillingDraft item = PrimaryBillingDrafts.newPrimaryBillingDraft("code-732", "title-408");
        assertEquals(PrimaryBillingDraftStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PrimaryBillingDraft item = PrimaryBillingDrafts.newPrimaryBillingDraft("code-732", "title-408");
        try {
            item.moveTo(PrimaryBillingDraftStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryBillingDraftStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PrimaryBillingDraft item = PrimaryBillingDrafts.newPrimaryBillingDraft("code-732", "title-408");
        item.setStatus(PrimaryBillingDraftStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryBillingDraftStatus.DRAFT), "move");
    }
}
