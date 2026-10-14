package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLiquidityScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredLiquidityScoreEngine engine = TieredLiquidityScoreEngines.defaultTieredLiquidityScoreEngine();
        TieredLiquidityScore item = TieredLiquidityScores.newTieredLiquidityScore("code-231", "title-516");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
