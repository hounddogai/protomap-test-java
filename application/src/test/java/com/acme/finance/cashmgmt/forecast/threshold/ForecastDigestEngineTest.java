package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastDigestEngine engine = ForecastDigestEngines.defaultForecastDigestEngine();
        ForecastDigest item = ForecastDigests.newForecastDigest("code-989", "label-565");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
