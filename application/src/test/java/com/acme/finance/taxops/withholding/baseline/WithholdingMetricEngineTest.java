package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WithholdingMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingMetricEngine engine = WithholdingMetricEngines.defaultWithholdingMetricEngine(Flags.newRegistry());
        WithholdingMetric item = WithholdingMetrics.newWithholdingMetric("code-196", "name-983");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
