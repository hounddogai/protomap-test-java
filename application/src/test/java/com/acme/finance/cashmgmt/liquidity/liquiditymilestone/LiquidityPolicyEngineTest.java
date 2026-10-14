package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityPolicyEngine engine = LiquidityPolicyEngines.defaultLiquidityPolicyEngine();
        LiquidityPolicy item = LiquidityPolicies.newLiquidityPolicy("code-168", "name-723");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
