package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingAccrualClaimTest {
    @Test
    void startsInCreated() {
        RollingAccrualClaim item = RollingAccrualClaims.newRollingAccrualClaim("code-549", "name-184");
        assertEquals(RollingAccrualClaimStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RollingAccrualClaim item = RollingAccrualClaims.newRollingAccrualClaim("code-549", "name-184");
        try {
            item.moveTo(RollingAccrualClaimStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingAccrualClaimStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingAccrualClaim item = RollingAccrualClaims.newRollingAccrualClaim("code-549", "name-184");
        item.setStatus(RollingAccrualClaimStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingAccrualClaimStatus.CREATED), "move");
    }
}
