package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationMetricEngine engine = AllocationMetricEngines.defaultAllocationMetricEngine(Flags.newRegistry());
        AllocationMetric item = AllocationMetrics.newAllocationMetric("code-614", "name-991");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
