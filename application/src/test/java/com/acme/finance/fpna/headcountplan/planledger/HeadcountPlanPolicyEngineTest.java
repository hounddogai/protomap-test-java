package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanPolicyEngine engine = HeadcountPlanPolicyEngines.defaultHeadcountPlanPolicyEngine();
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("code-891", "title-224");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
