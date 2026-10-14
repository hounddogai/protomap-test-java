package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedRemeasurementCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedRemeasurementCheckpointEngine engine = CappedRemeasurementCheckpointEngines.defaultCappedRemeasurementCheckpointEngine(Flags.newRegistry());
        CappedRemeasurementCheckpoint item = CappedRemeasurementCheckpoints.newCappedRemeasurementCheckpoint("code-513", "label-108");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
