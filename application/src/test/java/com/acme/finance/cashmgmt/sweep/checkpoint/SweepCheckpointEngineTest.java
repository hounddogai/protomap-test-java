package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SweepCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepCheckpointEngine engine = SweepCheckpointEngines.defaultSweepCheckpointEngine(Flags.newRegistry());
        SweepCheckpoint item = SweepCheckpoints.newSweepCheckpoint("code-493", "title-89");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
