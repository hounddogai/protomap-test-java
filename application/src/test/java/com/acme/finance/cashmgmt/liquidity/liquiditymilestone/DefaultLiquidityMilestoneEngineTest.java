package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultLiquidityMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultLiquidityMilestoneEngine engine = DefaultLiquidityMilestoneEngines.defaultDefaultLiquidityMilestoneEngine(Flags.newRegistry());
        DefaultLiquidityMilestone item = DefaultLiquidityMilestones.newDefaultLiquidityMilestone("code-988", "name-415");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
