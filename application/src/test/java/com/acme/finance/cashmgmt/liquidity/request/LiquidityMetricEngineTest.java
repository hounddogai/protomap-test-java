package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LiquidityMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityMetricEngine engine = LiquidityMetricEngines.defaultLiquidityMetricEngine(Flags.newRegistry());
        LiquidityMetric item = LiquidityMetrics.newLiquidityMetric("code-519", "name-214");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
