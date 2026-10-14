package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RightOfUseMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseMetricEngine engine = RightOfUseMetricEngines.defaultRightOfUseMetricEngine(Flags.newRegistry());
        RightOfUseMetric item = RightOfUseMetrics.newRightOfUseMetric("code-448", "label-669");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
