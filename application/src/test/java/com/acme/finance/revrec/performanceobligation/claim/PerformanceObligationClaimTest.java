package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationClaimTest {
    @Test
    void startsInPlanned() {
        PerformanceObligationClaim item = PerformanceObligationClaims.newPerformanceObligationClaim("code-570", "label-214");
        assertEquals(PerformanceObligationClaimStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PerformanceObligationClaim item = PerformanceObligationClaims.newPerformanceObligationClaim("code-570", "label-214");
        try {
            item.moveTo(PerformanceObligationClaimStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationClaimStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PerformanceObligationClaim item = PerformanceObligationClaims.newPerformanceObligationClaim("code-570", "label-214");
        item.setStatus(PerformanceObligationClaimStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationClaimStatus.PLANNED), "move");
    }
}
