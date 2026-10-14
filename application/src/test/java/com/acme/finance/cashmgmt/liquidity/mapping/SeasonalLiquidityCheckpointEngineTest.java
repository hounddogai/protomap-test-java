package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalLiquidityCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalLiquidityCheckpointEngine engine = SeasonalLiquidityCheckpointEngines.defaultSeasonalLiquidityCheckpointEngine(Flags.newRegistry());
        SeasonalLiquidityCheckpoint item = SeasonalLiquidityCheckpoints.newSeasonalLiquidityCheckpoint("code-629", "label-478");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
