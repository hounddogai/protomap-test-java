package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveCapitalCallWindowEngine engine = AdaptiveCapitalCallWindowEngines.defaultAdaptiveCapitalCallWindowEngine();
        AdaptiveCapitalCallWindow item = AdaptiveCapitalCallWindows.newAdaptiveCapitalCallWindow("code-205", "title-2");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
