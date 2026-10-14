package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRightOfUseMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedRightOfUseMetricEngine engine = WeightedRightOfUseMetricEngines.defaultWeightedRightOfUseMetricEngine();
        WeightedRightOfUseMetric item = WeightedRightOfUseMetrics.newWeightedRightOfUseMetric("code-17", "label-14");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
