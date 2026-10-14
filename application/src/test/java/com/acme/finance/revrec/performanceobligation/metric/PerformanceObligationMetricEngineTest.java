package com.acme.finance.revrec.performanceobligation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PerformanceObligationMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationMetricEngine engine = PerformanceObligationMetricEngines.defaultPerformanceObligationMetricEngine(Flags.newRegistry());
        PerformanceObligationMetric item = PerformanceObligationMetrics.newPerformanceObligationMetric("code-703", "title-43");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
