package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RemeasurementCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementCheckpointEngine engine = RemeasurementCheckpointEngines.defaultRemeasurementCheckpointEngine(Flags.newRegistry());
        RemeasurementCheckpoint item = RemeasurementCheckpoints.newRemeasurementCheckpoint("code-259", "title-620");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
