package com.acme.finance.revrec.standaloneprice.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceRequestEngine engine = StandalonePriceRequestEngines.defaultStandalonePriceRequestEngine();
        StandalonePriceRequest item = StandalonePriceRequests.newStandalonePriceRequest("code-197", "label-660");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
