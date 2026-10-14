package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPerformanceObligationPreferenceTest {
    @Test
    void startsInPlanned() {
        LegacyPerformanceObligationPreference item = LegacyPerformanceObligationPreferences.newLegacyPerformanceObligationPreference("code-774", "name-232");
        assertEquals(LegacyPerformanceObligationPreferenceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        LegacyPerformanceObligationPreference item = LegacyPerformanceObligationPreferences.newLegacyPerformanceObligationPreference("code-774", "name-232");
        try {
            item.moveTo(LegacyPerformanceObligationPreferenceStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyPerformanceObligationPreferenceStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LegacyPerformanceObligationPreference item = LegacyPerformanceObligationPreferences.newLegacyPerformanceObligationPreference("code-774", "name-232");
        item.setStatus(LegacyPerformanceObligationPreferenceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyPerformanceObligationPreferenceStatus.PLANNED), "move");
    }
}
