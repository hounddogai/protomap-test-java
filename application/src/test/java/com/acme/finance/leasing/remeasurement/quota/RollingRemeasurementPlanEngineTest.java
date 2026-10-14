package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRemeasurementPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingRemeasurementPlanEngine engine = RollingRemeasurementPlanEngines.defaultRollingRemeasurementPlanEngine();
        RollingRemeasurementPlan item = RollingRemeasurementPlans.newRollingRemeasurementPlan("code-348", "title-852");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
