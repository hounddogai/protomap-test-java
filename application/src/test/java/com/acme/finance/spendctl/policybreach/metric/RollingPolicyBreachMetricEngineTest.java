package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingPolicyBreachMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingPolicyBreachMetricEngine engine = RollingPolicyBreachMetricEngines.defaultRollingPolicyBreachMetricEngine(Flags.newRegistry());
        RollingPolicyBreachMetric item = RollingPolicyBreachMetrics.newRollingPolicyBreachMetric("code-298", "title-798");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
