package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PolicyBreachTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachTargetEngine engine = PolicyBreachTargetEngines.defaultPolicyBreachTargetEngine(Flags.newRegistry());
        PolicyBreachTarget item = PolicyBreachTargets.newPolicyBreachTarget("code-3", "name-282");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
