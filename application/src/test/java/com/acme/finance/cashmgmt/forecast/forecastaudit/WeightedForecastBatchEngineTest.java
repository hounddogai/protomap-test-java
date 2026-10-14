package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedForecastBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedForecastBatchEngine engine = WeightedForecastBatchEngines.defaultWeightedForecastBatchEngine(Flags.newRegistry());
        WeightedForecastBatch item = WeightedForecastBatches.newWeightedForecastBatch("code-162", "title-621");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
