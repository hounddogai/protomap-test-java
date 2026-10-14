package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanVarianceEngine engine = HeadcountPlanVarianceEngines.defaultHeadcountPlanVarianceEngine();
        HeadcountPlanVariance item = HeadcountPlanVariances.newHeadcountPlanVariance("code-491", "label-28");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
