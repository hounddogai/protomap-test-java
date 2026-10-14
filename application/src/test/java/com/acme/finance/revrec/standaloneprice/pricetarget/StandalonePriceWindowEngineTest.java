package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceWindowEngine engine = StandalonePriceWindowEngines.defaultStandalonePriceWindowEngine();
        StandalonePriceWindow item = StandalonePriceWindows.newStandalonePriceWindow("code-227", "label-201");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
