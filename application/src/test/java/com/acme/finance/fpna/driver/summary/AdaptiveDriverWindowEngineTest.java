package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDriverWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveDriverWindowEngine engine = AdaptiveDriverWindowEngines.defaultAdaptiveDriverWindowEngine();
        AdaptiveDriverWindow item = AdaptiveDriverWindows.newAdaptiveDriverWindow("code-376", "label-810");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
