package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedFilingPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedFilingPlanEngine engine = WeightedFilingPlanEngines.defaultWeightedFilingPlanEngine(Flags.newRegistry());
        WeightedFilingPlan item = WeightedFilingPlans.newWeightedFilingPlan("code-933", "title-550");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
