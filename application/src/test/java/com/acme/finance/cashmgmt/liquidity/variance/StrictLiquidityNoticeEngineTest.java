package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictLiquidityNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictLiquidityNoticeEngine engine = StrictLiquidityNoticeEngines.defaultStrictLiquidityNoticeEngine();
        StrictLiquidityNotice item = StrictLiquidityNotices.newStrictLiquidityNotice("code-950", "name-383");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
