package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationProfileTest {
    @Test
    void startsInOpen() {
        LenientPerformanceObligationProfile item = LenientPerformanceObligationProfiles.newLenientPerformanceObligationProfile("code-307", "name-835");
        assertEquals(LenientPerformanceObligationProfileStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        LenientPerformanceObligationProfile item = LenientPerformanceObligationProfiles.newLenientPerformanceObligationProfile("code-307", "name-835");
        try {
            item.moveTo(LenientPerformanceObligationProfileStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientPerformanceObligationProfileStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LenientPerformanceObligationProfile item = LenientPerformanceObligationProfiles.newLenientPerformanceObligationProfile("code-307", "name-835");
        item.setStatus(LenientPerformanceObligationProfileStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientPerformanceObligationProfileStatus.OPEN), "move");
    }
}
