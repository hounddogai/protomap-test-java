package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PerformanceObligationWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationWindowEngine engine = PerformanceObligationWindowEngines.defaultPerformanceObligationWindowEngine(Flags.newRegistry());
        PerformanceObligationWindow item = PerformanceObligationWindows.newPerformanceObligationWindow("code-35", "name-520");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
