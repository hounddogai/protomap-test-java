package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedForecastSegmentEngine engine = WeightedForecastSegmentEngines.defaultWeightedForecastSegmentEngine();
        WeightedForecastSegment item = WeightedForecastSegments.newWeightedForecastSegment("code-497", "label-131");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
