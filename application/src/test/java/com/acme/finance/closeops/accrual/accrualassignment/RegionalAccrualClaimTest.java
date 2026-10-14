package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAccrualClaimTest {
    @Test
    void startsInNew() {
        RegionalAccrualClaim item = RegionalAccrualClaims.newRegionalAccrualClaim("code-805", "name-12");
        assertEquals(RegionalAccrualClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        RegionalAccrualClaim item = RegionalAccrualClaims.newRegionalAccrualClaim("code-805", "name-12");
        try {
            item.moveTo(RegionalAccrualClaimStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalAccrualClaimStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RegionalAccrualClaim item = RegionalAccrualClaims.newRegionalAccrualClaim("code-805", "name-12");
        item.setStatus(RegionalAccrualClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalAccrualClaimStatus.NEW), "move");
    }
}
