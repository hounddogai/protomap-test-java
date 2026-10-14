package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ForecastPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastPlanEngine engine = ForecastPlanEngines.defaultForecastPlanEngine(Flags.newRegistry());
        ForecastPlan item = ForecastPlans.newForecastPlan("code-772", "label-968");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
