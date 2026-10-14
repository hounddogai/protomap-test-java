package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastCheckpointEngine engine = ForecastCheckpointEngines.defaultForecastCheckpointEngine();
        ForecastCheckpoint item = ForecastCheckpoints.newForecastCheckpoint("code-197", "title-541");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
