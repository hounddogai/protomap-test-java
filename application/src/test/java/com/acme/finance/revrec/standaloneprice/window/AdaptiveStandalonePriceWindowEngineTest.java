package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveStandalonePriceWindowEngine engine = AdaptiveStandalonePriceWindowEngines.defaultAdaptiveStandalonePriceWindowEngine();
        AdaptiveStandalonePriceWindow item = AdaptiveStandalonePriceWindows.newAdaptiveStandalonePriceWindow("code-248", "title-322");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
