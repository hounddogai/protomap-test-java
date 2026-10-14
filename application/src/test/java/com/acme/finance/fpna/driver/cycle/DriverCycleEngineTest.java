package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverCycleEngine engine = DriverCycleEngines.defaultDriverCycleEngine();
        DriverCycle item = DriverCycles.newDriverCycle("code-924", "label-285");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
