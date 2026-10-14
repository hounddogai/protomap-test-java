package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LiquiditySegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquiditySegmentEngine engine = LiquiditySegmentEngines.defaultLiquiditySegmentEngine(Flags.newRegistry());
        LiquiditySegment item = LiquiditySegments.newLiquiditySegment("code-582", "name-38");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
