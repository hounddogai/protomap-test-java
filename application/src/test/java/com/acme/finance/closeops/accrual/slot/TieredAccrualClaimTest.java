package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAccrualClaimTest {
    @Test
    void startsInNew() {
        TieredAccrualClaim item = TieredAccrualClaims.newTieredAccrualClaim("code-31", "name-310");
        assertEquals(TieredAccrualClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        TieredAccrualClaim item = TieredAccrualClaims.newTieredAccrualClaim("code-31", "name-310");
        try {
            item.moveTo(TieredAccrualClaimStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredAccrualClaimStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredAccrualClaim item = TieredAccrualClaims.newTieredAccrualClaim("code-31", "name-310");
        item.setStatus(TieredAccrualClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredAccrualClaimStatus.NEW), "move");
    }
}
