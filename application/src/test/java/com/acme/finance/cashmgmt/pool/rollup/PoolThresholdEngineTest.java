package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PoolThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolThresholdEngine engine = PoolThresholdEngines.defaultPoolThresholdEngine(Flags.newRegistry());
        PoolThreshold item = PoolThresholds.newPoolThreshold("code-848", "title-371");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
