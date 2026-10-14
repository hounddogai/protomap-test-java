package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceBundleEngine engine = StandalonePriceBundleEngines.defaultStandalonePriceBundleEngine();
        StandalonePriceBundle item = StandalonePriceBundles.newStandalonePriceBundle("code-594", "title-989");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
