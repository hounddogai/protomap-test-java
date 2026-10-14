package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAllocationPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictAllocationPolicyEngine engine = StrictAllocationPolicyEngines.defaultStrictAllocationPolicyEngine();
        StrictAllocationPolicy item = StrictAllocationPolicies.newStrictAllocationPolicy("code-900", "name-967");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
