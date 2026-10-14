package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LiquidityTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityTierEngine engine = LiquidityTierEngines.defaultLiquidityTierEngine(Flags.newRegistry());
        LiquidityTier item = LiquidityTiers.newLiquidityTier("code-661", "label-717");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
