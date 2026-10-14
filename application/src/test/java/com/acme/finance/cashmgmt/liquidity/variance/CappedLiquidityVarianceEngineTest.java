package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedLiquidityVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedLiquidityVarianceEngine engine = CappedLiquidityVarianceEngines.defaultCappedLiquidityVarianceEngine(Flags.newRegistry());
        CappedLiquidityVariance item = CappedLiquidityVariances.newCappedLiquidityVariance("code-595", "label-207");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
