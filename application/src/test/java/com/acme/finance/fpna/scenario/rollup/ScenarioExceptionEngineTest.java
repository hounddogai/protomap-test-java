package com.acme.finance.fpna.scenario.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScenarioExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioExceptionEngine engine = ScenarioExceptionEngines.defaultScenarioExceptionEngine(Flags.newRegistry());
        ScenarioException item = ScenarioExceptions.newScenarioException("code-310", "title-428");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
