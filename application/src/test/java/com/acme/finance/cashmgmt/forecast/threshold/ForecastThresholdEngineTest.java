package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ForecastThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastThresholdEngine engine = ForecastThresholdEngines.defaultForecastThresholdEngine(Flags.newRegistry());
        ForecastThreshold item = ForecastThresholds.newForecastThreshold("code-204", "label-530");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
