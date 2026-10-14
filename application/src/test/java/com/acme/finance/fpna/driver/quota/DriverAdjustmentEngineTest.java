package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverAdjustmentEngine engine = DriverAdjustmentEngines.defaultDriverAdjustmentEngine();
        DriverAdjustment item = DriverAdjustments.newDriverAdjustment("code-82", "title-128");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
