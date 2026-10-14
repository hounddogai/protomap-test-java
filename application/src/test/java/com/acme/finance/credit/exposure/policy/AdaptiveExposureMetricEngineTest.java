package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveExposureMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveExposureMetricEngine engine = AdaptiveExposureMetricEngines.defaultAdaptiveExposureMetricEngine(Flags.newRegistry());
        AdaptiveExposureMetric item = AdaptiveExposureMetrics.newAdaptiveExposureMetric("code-634", "label-341");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
