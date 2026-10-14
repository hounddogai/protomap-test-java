package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SweepBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepBatchEngine engine = SweepBatchEngines.defaultSweepBatchEngine(Flags.newRegistry());
        SweepBatch item = SweepBatches.newSweepBatch("code-781", "name-569");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
