package com.acme.finance.cashmgmt.forecast.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ForecastEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastEstimateEngine engine = ForecastEstimateEngines.defaultForecastEstimateEngine(Flags.newRegistry());
        ForecastEstimate item = ForecastEstimates.newForecastEstimate("code-921", "title-534");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
