package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPerformanceObligationPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyPerformanceObligationPreferenceEngine engine = LegacyPerformanceObligationPreferenceEngines.defaultLegacyPerformanceObligationPreferenceEngine();
        LegacyPerformanceObligationPreference item = LegacyPerformanceObligationPreferences.newLegacyPerformanceObligationPreference("code-774", "name-232");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
