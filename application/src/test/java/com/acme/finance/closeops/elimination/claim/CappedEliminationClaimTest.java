package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedEliminationClaimTest {
    @Test
    void startsInOpen() {
        CappedEliminationClaim item = CappedEliminationClaims.newCappedEliminationClaim("code-59", "title-993");
        assertEquals(CappedEliminationClaimStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CappedEliminationClaim item = CappedEliminationClaims.newCappedEliminationClaim("code-59", "title-993");
        try {
            item.moveTo(CappedEliminationClaimStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedEliminationClaimStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedEliminationClaim item = CappedEliminationClaims.newCappedEliminationClaim("code-59", "title-993");
        item.setStatus(CappedEliminationClaimStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedEliminationClaimStatus.OPEN), "move");
    }
}
