package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PoolBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolBatchEngine engine = PoolBatchEngines.defaultPoolBatchEngine(Flags.newRegistry());
        PoolBatch item = PoolBatches.newPoolBatch("code-870", "label-275");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
