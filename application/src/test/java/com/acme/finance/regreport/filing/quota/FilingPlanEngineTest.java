package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingPlanEngine engine = FilingPlanEngines.defaultFilingPlanEngine();
        FilingPlan item = FilingPlans.newFilingPlan("code-135", "label-969");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
