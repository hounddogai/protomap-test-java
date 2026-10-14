package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPerformanceObligationTierTest {
    @Test
    void startsInOpen() {
        CappedPerformanceObligationTier item = CappedPerformanceObligationTiers.newCappedPerformanceObligationTier("code-435", "label-128");
        assertEquals(CappedPerformanceObligationTierStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CappedPerformanceObligationTier item = CappedPerformanceObligationTiers.newCappedPerformanceObligationTier("code-435", "label-128");
        try {
            item.moveTo(CappedPerformanceObligationTierStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedPerformanceObligationTierStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedPerformanceObligationTier item = CappedPerformanceObligationTiers.newCappedPerformanceObligationTier("code-435", "label-128");
        item.setStatus(CappedPerformanceObligationTierStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedPerformanceObligationTierStatus.OPEN), "move");
    }
}
