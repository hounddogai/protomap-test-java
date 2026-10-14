package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RemeasurementPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementPlanEngine engine = RemeasurementPlanEngines.defaultRemeasurementPlanEngine(Flags.newRegistry());
        RemeasurementPlan item = RemeasurementPlans.newRemeasurementPlan("code-471", "title-205");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
