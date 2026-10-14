package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitMetricEngine engine = SpendLimitMetricEngines.defaultSpendLimitMetricEngine();
        SpendLimitMetric item = SpendLimitMetrics.newSpendLimitMetric("code-674", "title-912");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
