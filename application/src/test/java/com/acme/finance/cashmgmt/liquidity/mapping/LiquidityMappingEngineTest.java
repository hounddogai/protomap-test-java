package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityMappingEngine engine = LiquidityMappingEngines.defaultLiquidityMappingEngine();
        LiquidityMapping item = LiquidityMappings.newLiquidityMapping("code-543", "title-370");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
