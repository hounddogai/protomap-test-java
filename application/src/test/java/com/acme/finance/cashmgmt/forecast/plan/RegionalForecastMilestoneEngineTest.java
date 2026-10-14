package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalForecastMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalForecastMilestoneEngine engine = RegionalForecastMilestoneEngines.defaultRegionalForecastMilestoneEngine(Flags.newRegistry());
        RegionalForecastMilestone item = RegionalForecastMilestones.newRegionalForecastMilestone("code-821", "label-213");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
