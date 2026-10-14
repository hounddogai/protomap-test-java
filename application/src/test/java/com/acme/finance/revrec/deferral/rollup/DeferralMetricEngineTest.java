package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DeferralMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralMetricEngine engine = DeferralMetricEngines.defaultDeferralMetricEngine(Flags.newRegistry());
        DeferralMetric item = DeferralMetrics.newDeferralMetric("code-506", "title-171");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
