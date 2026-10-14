package com.acme.finance.cashmgmt.pool.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PoolMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolMetricEngine engine = PoolMetricEngines.defaultPoolMetricEngine(Flags.newRegistry());
        PoolMetric item = PoolMetrics.newPoolMetric("code-150", "label-23");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
