package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalDraftTest {
    @Test
    void startsInProposed() {
        RenewalDraft item = RenewalDrafts.newRenewalDraft("code-672", "name-306");
        assertEquals(RenewalDraftStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RenewalDraft item = RenewalDrafts.newRenewalDraft("code-672", "name-306");
        try {
            item.moveTo(RenewalDraftStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalDraftStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RenewalDraft item = RenewalDrafts.newRenewalDraft("code-672", "name-306");
        item.setStatus(RenewalDraftStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalDraftStatus.PROPOSED), "move");
    }
}
