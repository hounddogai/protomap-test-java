package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCreditLineMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveCreditLineMappingEngine engine = AdaptiveCreditLineMappingEngines.defaultAdaptiveCreditLineMappingEngine();
        AdaptiveCreditLineMapping item = AdaptiveCreditLineMappings.newAdaptiveCreditLineMapping("code-652", "name-237");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
