package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementAssignmentEngine engine = RemeasurementAssignmentEngines.defaultRemeasurementAssignmentEngine();
        RemeasurementAssignment item = RemeasurementAssignments.newRemeasurementAssignment("code-805", "name-851");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
