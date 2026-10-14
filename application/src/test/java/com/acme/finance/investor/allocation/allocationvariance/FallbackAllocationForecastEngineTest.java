package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackAllocationForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackAllocationForecastEngine engine = FallbackAllocationForecastEngines.defaultFallbackAllocationForecastEngine(Flags.newRegistry());
        FallbackAllocationForecast item = FallbackAllocationForecasts.newFallbackAllocationForecast("code-402", "title-194");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
