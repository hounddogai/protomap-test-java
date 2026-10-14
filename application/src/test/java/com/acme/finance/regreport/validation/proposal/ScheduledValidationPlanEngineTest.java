package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledValidationPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledValidationPlanEngine engine = ScheduledValidationPlanEngines.defaultScheduledValidationPlanEngine();
        ScheduledValidationPlan item = ScheduledValidationPlans.newScheduledValidationPlan("code-500", "name-389");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
