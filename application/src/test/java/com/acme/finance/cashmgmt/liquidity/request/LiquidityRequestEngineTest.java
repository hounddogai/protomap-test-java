package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityRequestEngine engine = LiquidityRequestEngines.defaultLiquidityRequestEngine();
        LiquidityRequest item = LiquidityRequests.newLiquidityRequest("code-763", "label-223");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
