package com.acme.finance.spendctl.policybreach.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientPolicyBreachTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientPolicyBreachTargetEngine engine = LenientPolicyBreachTargetEngines.defaultLenientPolicyBreachTargetEngine(Flags.newRegistry());
        LenientPolicyBreachTarget item = LenientPolicyBreachTargets.newLenientPolicyBreachTarget("code-447", "name-140");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
