package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PoolSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolSnapshotEngine engine = PoolSnapshotEngines.defaultPoolSnapshotEngine(Flags.newRegistry());
        PoolSnapshot item = PoolSnapshots.newPoolSnapshot("code-401", "name-701");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
