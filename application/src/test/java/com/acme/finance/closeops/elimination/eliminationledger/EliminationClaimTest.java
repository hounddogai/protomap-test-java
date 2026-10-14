package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationClaimTest {
    @Test
    void startsInNew() {
        EliminationClaim item = EliminationClaims.newEliminationClaim("code-773", "title-818");
        assertEquals(EliminationClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        EliminationClaim item = EliminationClaims.newEliminationClaim("code-773", "title-818");
        try {
            item.moveTo(EliminationClaimStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationClaimStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        EliminationClaim item = EliminationClaims.newEliminationClaim("code-773", "title-818");
        item.setStatus(EliminationClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationClaimStatus.NEW), "move");
    }
}
