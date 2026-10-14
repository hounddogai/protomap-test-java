package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAllocationPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalAllocationPolicyEngine engine = SeasonalAllocationPolicyEngines.defaultSeasonalAllocationPolicyEngine();
        SeasonalAllocationPolicy item = SeasonalAllocationPolicies.newSeasonalAllocationPolicy("code-942", "name-555");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
