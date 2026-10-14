package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ForecastVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastVarianceEngine engine = ForecastVarianceEngines.defaultForecastVarianceEngine(Flags.newRegistry());
        ForecastVariance item = ForecastVariances.newForecastVariance("code-136", "title-308");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
