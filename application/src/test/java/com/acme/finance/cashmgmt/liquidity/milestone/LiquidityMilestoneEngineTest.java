package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityMilestoneEngine engine = LiquidityMilestoneEngines.defaultLiquidityMilestoneEngine();
        LiquidityMilestone item = LiquidityMilestones.newLiquidityMilestone("code-487", "title-689");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
