package com.acme.finance.investor.distribution.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DistributionMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionMetricEngine engine = DistributionMetricEngines.defaultDistributionMetricEngine(Flags.newRegistry());
        DistributionMetric item = DistributionMetrics.newDistributionMetric("code-56", "name-962");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
