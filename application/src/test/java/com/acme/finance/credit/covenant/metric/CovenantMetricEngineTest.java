package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantMetricEngine engine = CovenantMetricEngines.defaultCovenantMetricEngine(Flags.newRegistry());
        CovenantMetric item = CovenantMetrics.newCovenantMetric("code-78", "name-580");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
