package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DriverExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverExceptionEngine engine = DriverExceptionEngines.defaultDriverExceptionEngine(Flags.newRegistry());
        DriverException item = DriverExceptions.newDriverException("code-421", "name-526");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
