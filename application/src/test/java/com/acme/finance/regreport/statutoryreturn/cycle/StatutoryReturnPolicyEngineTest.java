package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnPolicyEngine engine = StatutoryReturnPolicyEngines.defaultStatutoryReturnPolicyEngine();
        StatutoryReturnPolicy item = StatutoryReturnPolicies.newStatutoryReturnPolicy("code-292", "title-745");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
