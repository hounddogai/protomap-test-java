package com.acme.finance.revrec.performanceobligation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationTierTest {
    @Test
    void startsInOpen() {
        PerformanceObligationTier item = PerformanceObligationTiers.newPerformanceObligationTier("code-257", "name-639");
        assertEquals(PerformanceObligationTierStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PerformanceObligationTier item = PerformanceObligationTiers.newPerformanceObligationTier("code-257", "name-639");
        try {
            item.moveTo(PerformanceObligationTierStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationTierStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PerformanceObligationTier item = PerformanceObligationTiers.newPerformanceObligationTier("code-257", "name-639");
        item.setStatus(PerformanceObligationTierStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationTierStatus.OPEN), "move");
    }
}
