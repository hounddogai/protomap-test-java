package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationTargetTest {
    @Test
    void startsInRequested() {
        PerformanceObligationTarget item = PerformanceObligationTargets.newPerformanceObligationTarget("code-287", "name-480");
        assertEquals(PerformanceObligationTargetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PerformanceObligationTarget item = PerformanceObligationTargets.newPerformanceObligationTarget("code-287", "name-480");
        try {
            item.moveTo(PerformanceObligationTargetStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationTargetStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PerformanceObligationTarget item = PerformanceObligationTargets.newPerformanceObligationTarget("code-287", "name-480");
        item.setStatus(PerformanceObligationTargetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationTargetStatus.REQUESTED), "move");
    }
}
