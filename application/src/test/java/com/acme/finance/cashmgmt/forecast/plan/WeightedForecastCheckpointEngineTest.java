package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedForecastCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedForecastCheckpointEngine engine = WeightedForecastCheckpointEngines.defaultWeightedForecastCheckpointEngine(Flags.newRegistry());
        WeightedForecastCheckpoint item = WeightedForecastCheckpoints.newWeightedForecastCheckpoint("code-193", "label-339");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
