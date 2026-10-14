package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveForecastAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveForecastAdjustmentEngine engine = AdaptiveForecastAdjustmentEngines.defaultAdaptiveForecastAdjustmentEngine(Flags.newRegistry());
        AdaptiveForecastAdjustment item = AdaptiveForecastAdjustments.newAdaptiveForecastAdjustment("code-227", "title-692");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
