package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingJournalClaimTest {
    @Test
    void startsInProposed() {
        RollingJournalClaim item = RollingJournalClaims.newRollingJournalClaim("code-303", "title-151");
        assertEquals(RollingJournalClaimStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RollingJournalClaim item = RollingJournalClaims.newRollingJournalClaim("code-303", "title-151");
        try {
            item.moveTo(RollingJournalClaimStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingJournalClaimStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingJournalClaim item = RollingJournalClaims.newRollingJournalClaim("code-303", "title-151");
        item.setStatus(RollingJournalClaimStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingJournalClaimStatus.PROPOSED), "move");
    }
}
