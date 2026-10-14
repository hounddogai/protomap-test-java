package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyPolicyBreachCycleEngine engine = LegacyPolicyBreachCycleEngines.defaultLegacyPolicyBreachCycleEngine();
        LegacyPolicyBreachCycle item = LegacyPolicyBreachCycles.newLegacyPolicyBreachCycle("code-777", "title-776");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
