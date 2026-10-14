package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCapitalCallDraftTest {
    @Test
    void startsInRequested() {
        PendingCapitalCallDraft item = PendingCapitalCallDrafts.newPendingCapitalCallDraft("code-455", "label-636");
        assertEquals(PendingCapitalCallDraftStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        PendingCapitalCallDraft item = PendingCapitalCallDrafts.newPendingCapitalCallDraft("code-455", "label-636");
        try {
            item.moveTo(PendingCapitalCallDraftStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingCapitalCallDraftStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingCapitalCallDraft item = PendingCapitalCallDrafts.newPendingCapitalCallDraft("code-455", "label-636");
        item.setStatus(PendingCapitalCallDraftStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingCapitalCallDraftStatus.REQUESTED), "move");
    }
}
