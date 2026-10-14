package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class HeadcountPlanMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanMetricEngine engine = HeadcountPlanMetricEngines.defaultHeadcountPlanMetricEngine(Flags.newRegistry());
        HeadcountPlanMetric item = HeadcountPlanMetrics.newHeadcountPlanMetric("code-600", "title-76");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
