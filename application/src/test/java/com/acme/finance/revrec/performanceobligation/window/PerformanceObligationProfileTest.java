package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationProfileTest {
    @Test
    void startsInProposed() {
        PerformanceObligationProfile item = PerformanceObligationProfiles.newPerformanceObligationProfile("code-554", "title-886");
        assertEquals(PerformanceObligationProfileStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PerformanceObligationProfile item = PerformanceObligationProfiles.newPerformanceObligationProfile("code-554", "title-886");
        try {
            item.moveTo(PerformanceObligationProfileStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationProfileStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PerformanceObligationProfile item = PerformanceObligationProfiles.newPerformanceObligationProfile("code-554", "title-886");
        item.setStatus(PerformanceObligationProfileStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationProfileStatus.PROPOSED), "move");
    }
}
