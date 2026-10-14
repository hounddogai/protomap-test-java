package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantClaimTest {
    @Test
    void startsInNew() {
        CovenantClaim item = CovenantClaims.newCovenantClaim("code-280", "label-947");
        assertEquals(CovenantClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        CovenantClaim item = CovenantClaims.newCovenantClaim("code-280", "label-947");
        try {
            item.moveTo(CovenantClaimStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantClaimStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CovenantClaim item = CovenantClaims.newCovenantClaim("code-280", "label-947");
        item.setStatus(CovenantClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantClaimStatus.NEW), "move");
    }
}
