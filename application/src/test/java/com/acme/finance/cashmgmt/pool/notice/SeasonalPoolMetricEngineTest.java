package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPoolMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalPoolMetricEngine engine = SeasonalPoolMetricEngines.defaultSeasonalPoolMetricEngine();
        SeasonalPoolMetric item = SeasonalPoolMetrics.newSeasonalPoolMetric("code-811", "label-941");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
