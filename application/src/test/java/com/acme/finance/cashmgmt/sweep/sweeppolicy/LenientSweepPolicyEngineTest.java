package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientSweepPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientSweepPolicyEngine engine = LenientSweepPolicyEngines.defaultLenientSweepPolicyEngine();
        LenientSweepPolicy item = LenientSweepPolicies.newLenientSweepPolicy("code-584", "title-156");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
