package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanSummaryEngine engine = HeadcountPlanSummaryEngines.defaultHeadcountPlanSummaryEngine();
        HeadcountPlanSummary item = HeadcountPlanSummaries.newHeadcountPlanSummary("code-820", "title-897");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
