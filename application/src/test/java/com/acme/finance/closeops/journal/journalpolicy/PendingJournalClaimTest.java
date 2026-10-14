package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingJournalClaimTest {
    @Test
    void startsInProposed() {
        PendingJournalClaim item = PendingJournalClaims.newPendingJournalClaim("code-357", "title-685");
        assertEquals(PendingJournalClaimStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        PendingJournalClaim item = PendingJournalClaims.newPendingJournalClaim("code-357", "title-685");
        try {
            item.moveTo(PendingJournalClaimStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingJournalClaimStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingJournalClaim item = PendingJournalClaims.newPendingJournalClaim("code-357", "title-685");
        item.setStatus(PendingJournalClaimStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingJournalClaimStatus.PROPOSED), "move");
    }
}
