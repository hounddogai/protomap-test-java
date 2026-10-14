package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveRatingMappingEngine engine = AdaptiveRatingMappingEngines.defaultAdaptiveRatingMappingEngine();
        AdaptiveRatingMapping item = AdaptiveRatingMappings.newAdaptiveRatingMapping("code-337", "name-253");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
