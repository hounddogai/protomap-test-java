package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastAdjustmentEngine engine = ForecastAdjustmentEngines.defaultForecastAdjustmentEngine();
        ForecastAdjustment item = ForecastAdjustments.newForecastAdjustment("code-890", "label-192");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
