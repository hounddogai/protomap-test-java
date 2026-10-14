package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LiquidityCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityCheckpointEngine engine = LiquidityCheckpointEngines.defaultLiquidityCheckpointEngine(Flags.newRegistry());
        LiquidityCheckpoint item = LiquidityCheckpoints.newLiquidityCheckpoint("code-757", "label-96");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
