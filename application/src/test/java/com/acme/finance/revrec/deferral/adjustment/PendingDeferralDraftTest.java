package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDeferralDraftTest {
    @Test
    void startsInIdle() {
        PendingDeferralDraft item = PendingDeferralDrafts.newPendingDeferralDraft("code-431", "label-378");
        assertEquals(PendingDeferralDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        PendingDeferralDraft item = PendingDeferralDrafts.newPendingDeferralDraft("code-431", "label-378");
        try {
            item.moveTo(PendingDeferralDraftStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingDeferralDraftStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PendingDeferralDraft item = PendingDeferralDrafts.newPendingDeferralDraft("code-431", "label-378");
        item.setStatus(PendingDeferralDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingDeferralDraftStatus.IDLE), "move");
    }
}
