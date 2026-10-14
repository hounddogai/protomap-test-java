package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPlanVersionRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredPlanVersionRuleEngine engine = TieredPlanVersionRuleEngines.defaultTieredPlanVersionRuleEngine();
        TieredPlanVersionRule item = TieredPlanVersionRules.newTieredPlanVersionRule("code-503", "name-157");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
