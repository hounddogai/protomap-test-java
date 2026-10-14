package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PerformanceObligationProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationProfileEngine engine = PerformanceObligationProfileEngines.defaultPerformanceObligationProfileEngine(Flags.newRegistry());
        PerformanceObligationProfile item = PerformanceObligationProfiles.newPerformanceObligationProfile("code-554", "title-886");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
