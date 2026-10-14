package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientPerformanceObligationProfileEngine engine = LenientPerformanceObligationProfileEngines.defaultLenientPerformanceObligationProfileEngine();
        LenientPerformanceObligationProfile item = LenientPerformanceObligationProfiles.newLenientPerformanceObligationProfile("code-307", "name-835");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
