package com.acme.finance.cashmgmt.pool.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolClaimTest {
    @Test
    void startsInOpen() {
        PoolClaim item = PoolClaims.newPoolClaim("code-446", "label-424");
        assertEquals(PoolClaimStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        PoolClaim item = PoolClaims.newPoolClaim("code-446", "label-424");
        try {
            item.moveTo(PoolClaimStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolClaimStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PoolClaim item = PoolClaims.newPoolClaim("code-446", "label-424");
        item.setStatus(PoolClaimStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolClaimStatus.OPEN), "move");
    }
}
