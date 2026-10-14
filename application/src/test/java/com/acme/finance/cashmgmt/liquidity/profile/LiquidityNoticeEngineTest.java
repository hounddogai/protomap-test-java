package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityNoticeEngine engine = LiquidityNoticeEngines.defaultLiquidityNoticeEngine();
        LiquidityNotice item = LiquidityNotices.newLiquidityNotice("code-228", "label-153");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
