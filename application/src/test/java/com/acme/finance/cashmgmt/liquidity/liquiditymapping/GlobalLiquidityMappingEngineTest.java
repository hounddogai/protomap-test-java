package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLiquidityMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalLiquidityMappingEngine engine = GlobalLiquidityMappingEngines.defaultGlobalLiquidityMappingEngine();
        GlobalLiquidityMapping item = GlobalLiquidityMappings.newGlobalLiquidityMapping("code-104", "label-250");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
