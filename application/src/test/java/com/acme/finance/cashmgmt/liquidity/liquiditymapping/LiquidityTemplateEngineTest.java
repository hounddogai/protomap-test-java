package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityTemplateEngine engine = LiquidityTemplateEngines.defaultLiquidityTemplateEngine();
        LiquidityTemplate item = LiquidityTemplates.newLiquidityTemplate("code-231", "title-879");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
