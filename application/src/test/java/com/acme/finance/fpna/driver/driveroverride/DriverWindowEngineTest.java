package com.acme.finance.fpna.driver.driveroverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverWindowEngine engine = DriverWindowEngines.defaultDriverWindowEngine();
        DriverWindow item = DriverWindows.newDriverWindow("code-564", "label-364");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
