package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredCovenantClaimTest {
    @Test
    void startsInDraft() {
        TieredCovenantClaim item = TieredCovenantClaims.newTieredCovenantClaim("code-435", "label-97");
        assertEquals(TieredCovenantClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        TieredCovenantClaim item = TieredCovenantClaims.newTieredCovenantClaim("code-435", "label-97");
        try {
            item.moveTo(TieredCovenantClaimStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredCovenantClaimStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TieredCovenantClaim item = TieredCovenantClaims.newTieredCovenantClaim("code-435", "label-97");
        item.setStatus(TieredCovenantClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredCovenantClaimStatus.DRAFT), "move");
    }
}
