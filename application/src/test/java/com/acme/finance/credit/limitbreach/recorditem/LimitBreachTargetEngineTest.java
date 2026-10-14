package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LimitBreachTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachTargetEngine engine = LimitBreachTargetEngines.defaultLimitBreachTargetEngine(Flags.newRegistry());
        LimitBreachTarget item = LimitBreachTargets.newLimitBreachTarget("code-933", "name-438");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
