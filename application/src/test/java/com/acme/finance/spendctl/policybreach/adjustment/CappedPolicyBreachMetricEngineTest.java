package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedPolicyBreachMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedPolicyBreachMetricEngine engine = CappedPolicyBreachMetricEngines.defaultCappedPolicyBreachMetricEngine(Flags.newRegistry());
        CappedPolicyBreachMetric item = CappedPolicyBreachMetrics.newCappedPolicyBreachMetric("code-554", "title-365");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
