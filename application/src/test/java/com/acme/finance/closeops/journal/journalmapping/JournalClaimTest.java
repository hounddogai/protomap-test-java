package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalClaimTest {
    @Test
    void startsInNew() {
        JournalClaim item = JournalClaims.newJournalClaim("code-171", "label-213");
        assertEquals(JournalClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        JournalClaim item = JournalClaims.newJournalClaim("code-171", "label-213");
        try {
            item.moveTo(JournalClaimStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalClaimStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        JournalClaim item = JournalClaims.newJournalClaim("code-171", "label-213");
        item.setStatus(JournalClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalClaimStatus.NEW), "move");
    }
}
