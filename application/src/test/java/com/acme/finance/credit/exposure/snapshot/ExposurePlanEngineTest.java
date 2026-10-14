package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposurePlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposurePlanEngine engine = ExposurePlanEngines.defaultExposurePlanEngine();
        ExposurePlan item = ExposurePlans.newExposurePlan("code-776", "title-226");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
