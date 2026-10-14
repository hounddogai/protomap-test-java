package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictJournalClaimTest {
    @Test
    void startsInOpen() {
        StrictJournalClaim item = StrictJournalClaims.newStrictJournalClaim("code-230", "name-206");
        assertEquals(StrictJournalClaimStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        StrictJournalClaim item = StrictJournalClaims.newStrictJournalClaim("code-230", "name-206");
        try {
            item.moveTo(StrictJournalClaimStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictJournalClaimStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StrictJournalClaim item = StrictJournalClaims.newStrictJournalClaim("code-230", "name-206");
        item.setStatus(StrictJournalClaimStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictJournalClaimStatus.OPEN), "move");
    }
}
