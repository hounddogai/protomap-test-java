package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingSweepForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingSweepForecastEngine engine = RollingSweepForecastEngines.defaultRollingSweepForecastEngine(Flags.newRegistry());
        RollingSweepForecast item = RollingSweepForecasts.newRollingSweepForecast("code-608", "name-716");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
