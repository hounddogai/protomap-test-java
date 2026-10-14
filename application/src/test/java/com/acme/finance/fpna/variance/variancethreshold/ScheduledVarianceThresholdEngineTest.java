package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledVarianceThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledVarianceThresholdEngine engine = ScheduledVarianceThresholdEngines.defaultScheduledVarianceThresholdEngine();
        ScheduledVarianceThreshold item = ScheduledVarianceThresholds.newScheduledVarianceThreshold("code-28", "label-944");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
