package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAmortizationClaimTest {
    @Test
    void startsInNew() {
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("code-462", "title-53");
        assertEquals(TieredAmortizationClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("code-462", "title-53");
        try {
            item.moveTo(TieredAmortizationClaimStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredAmortizationClaimStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("code-462", "title-53");
        item.setStatus(TieredAmortizationClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredAmortizationClaimStatus.NEW), "move");
    }
}
