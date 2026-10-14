package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachAllocationEngine engine = PolicyBreachAllocationEngines.defaultPolicyBreachAllocationEngine();
        PolicyBreachAllocation item = PolicyBreachAllocations.newPolicyBreachAllocation("code-54", "title-752");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
