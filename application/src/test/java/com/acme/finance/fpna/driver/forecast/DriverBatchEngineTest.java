package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverBatchEngine engine = DriverBatchEngines.defaultDriverBatchEngine();
        DriverBatch item = DriverBatches.newDriverBatch("code-580", "title-645");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
