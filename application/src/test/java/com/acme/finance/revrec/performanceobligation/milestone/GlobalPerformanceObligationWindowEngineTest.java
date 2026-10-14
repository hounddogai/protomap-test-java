package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalPerformanceObligationWindowEngine engine = GlobalPerformanceObligationWindowEngines.defaultGlobalPerformanceObligationWindowEngine(
                Flags.newRegistry());
        GlobalPerformanceObligationWindow item = GlobalPerformanceObligationWindows.newGlobalPerformanceObligationWindow("code-357", "name-2");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
