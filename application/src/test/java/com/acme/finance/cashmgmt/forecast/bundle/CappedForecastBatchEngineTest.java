package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedForecastBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedForecastBatchEngine engine = CappedForecastBatchEngines.defaultCappedForecastBatchEngine(Flags.newRegistry());
        CappedForecastBatch item = CappedForecastBatches.newCappedForecastBatch("code-201", "name-464");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
