package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFilingDraftTest {
    @Test
    void startsInProposed() {
        PendingFilingDraft item = PendingFilingDrafts.newPendingFilingDraft("code-356", "label-224");
        assertEquals(PendingFilingDraftStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        PendingFilingDraft item = PendingFilingDrafts.newPendingFilingDraft("code-356", "label-224");
        try {
            item.moveTo(PendingFilingDraftStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingFilingDraftStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingFilingDraft item = PendingFilingDrafts.newPendingFilingDraft("code-356", "label-224");
        item.setStatus(PendingFilingDraftStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingFilingDraftStatus.PROPOSED), "move");
    }
}
