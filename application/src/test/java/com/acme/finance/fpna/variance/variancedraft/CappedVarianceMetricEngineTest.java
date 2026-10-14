package com.acme.finance.fpna.variance.variancedraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedVarianceMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedVarianceMetricEngine engine = CappedVarianceMetricEngines.defaultCappedVarianceMetricEngine(Flags.newRegistry());
        CappedVarianceMetric item = CappedVarianceMetrics.newCappedVarianceMetric("code-401", "label-449");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
