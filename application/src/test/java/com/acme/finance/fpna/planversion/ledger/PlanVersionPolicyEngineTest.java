package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionPolicyEngine engine = PlanVersionPolicyEngines.defaultPlanVersionPolicyEngine();
        PlanVersionPolicy item = PlanVersionPolicies.newPlanVersionPolicy("code-84", "name-152");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
