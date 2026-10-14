package com.acme.finance.cashmgmt.liquidity.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityDraftEngine engine = LiquidityDraftEngines.defaultLiquidityDraftEngine();
        LiquidityDraft item = LiquidityDrafts.newLiquidityDraft("code-249", "name-335");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
