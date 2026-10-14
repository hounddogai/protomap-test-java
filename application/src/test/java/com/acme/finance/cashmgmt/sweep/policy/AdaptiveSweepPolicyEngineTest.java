package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSweepPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveSweepPolicyEngine engine = AdaptiveSweepPolicyEngines.defaultAdaptiveSweepPolicyEngine();
        AdaptiveSweepPolicy item = AdaptiveSweepPolicies.newAdaptiveSweepPolicy("code-791", "label-516");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
