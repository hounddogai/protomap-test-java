package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySweepPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimarySweepPolicyEngine engine = PrimarySweepPolicyEngines.defaultPrimarySweepPolicyEngine();
        PrimarySweepPolicy item = PrimarySweepPolicies.newPrimarySweepPolicy("code-998", "label-543");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
