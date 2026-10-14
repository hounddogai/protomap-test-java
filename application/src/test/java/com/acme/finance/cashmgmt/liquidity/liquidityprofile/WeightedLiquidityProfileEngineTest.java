package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedLiquidityProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedLiquidityProfileEngine engine = WeightedLiquidityProfileEngines.defaultWeightedLiquidityProfileEngine();
        WeightedLiquidityProfile item = WeightedLiquidityProfiles.newWeightedLiquidityProfile("code-343", "name-957");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
