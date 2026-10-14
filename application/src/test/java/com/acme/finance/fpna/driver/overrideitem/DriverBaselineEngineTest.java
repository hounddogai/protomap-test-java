package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverBaselineEngine engine = DriverBaselineEngines.defaultDriverBaselineEngine();
        DriverBaseline item = DriverBaselines.newDriverBaseline("code-987", "title-967");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
