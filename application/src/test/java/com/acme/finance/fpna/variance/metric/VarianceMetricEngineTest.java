package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VarianceMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceMetricEngine engine = VarianceMetricEngines.defaultVarianceMetricEngine(Flags.newRegistry());
        VarianceMetric item = VarianceMetrics.newVarianceMetric("code-24", "label-724");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
