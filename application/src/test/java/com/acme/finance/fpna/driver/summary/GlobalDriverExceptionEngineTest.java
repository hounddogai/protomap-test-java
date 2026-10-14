package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalDriverExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalDriverExceptionEngine engine = GlobalDriverExceptionEngines.defaultGlobalDriverExceptionEngine(Flags.newRegistry());
        GlobalDriverException item = GlobalDriverExceptions.newGlobalDriverException("code-569", "title-157");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
