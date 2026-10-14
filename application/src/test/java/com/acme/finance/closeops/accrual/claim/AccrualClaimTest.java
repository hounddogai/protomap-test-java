package com.acme.finance.closeops.accrual.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualClaimTest {
    @Test
    void startsInProposed() {
        AccrualClaim item = AccrualClaims.newAccrualClaim("code-151", "label-404");
        assertEquals(AccrualClaimStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        AccrualClaim item = AccrualClaims.newAccrualClaim("code-151", "label-404");
        try {
            item.moveTo(AccrualClaimStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualClaimStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AccrualClaim item = AccrualClaims.newAccrualClaim("code-151", "label-404");
        item.setStatus(AccrualClaimStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualClaimStatus.PROPOSED), "move");
    }
}
