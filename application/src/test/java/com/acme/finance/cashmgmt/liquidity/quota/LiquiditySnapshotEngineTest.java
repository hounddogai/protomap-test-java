package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LiquiditySnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquiditySnapshotEngine engine = LiquiditySnapshotEngines.defaultLiquiditySnapshotEngine(Flags.newRegistry());
        LiquiditySnapshot item = LiquiditySnapshots.newLiquiditySnapshot("code-936", "label-697");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
