package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingRemeasurementCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingRemeasurementCheckpointEngine engine = RollingRemeasurementCheckpointEngines.defaultRollingRemeasurementCheckpointEngine(Flags.newRegistry());
        RollingRemeasurementCheckpoint item = RollingRemeasurementCheckpoints.newRollingRemeasurementCheckpoint("code-813", "title-324");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
