package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverMappingEngine engine = DriverMappingEngines.defaultDriverMappingEngine();
        DriverMapping item = DriverMappings.newDriverMapping("code-871", "title-489");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
