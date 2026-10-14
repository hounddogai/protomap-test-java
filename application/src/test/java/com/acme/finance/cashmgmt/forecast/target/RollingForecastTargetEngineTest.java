package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingForecastTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingForecastTargetEngine engine = RollingForecastTargetEngines.defaultRollingForecastTargetEngine(Flags.newRegistry());
        RollingForecastTarget item = RollingForecastTargets.newRollingForecastTarget("code-553", "label-177");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
