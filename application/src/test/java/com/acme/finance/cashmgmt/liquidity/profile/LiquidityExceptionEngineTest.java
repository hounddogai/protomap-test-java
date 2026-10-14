package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityExceptionEngine engine = LiquidityExceptionEngines.defaultLiquidityExceptionEngine();
        LiquidityException item = LiquidityExceptions.newLiquidityException("code-60", "name-873");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
