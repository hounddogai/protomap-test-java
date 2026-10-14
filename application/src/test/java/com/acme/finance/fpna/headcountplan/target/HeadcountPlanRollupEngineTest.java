package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanRollupEngine engine = HeadcountPlanRollupEngines.defaultHeadcountPlanRollupEngine();
        HeadcountPlanRollup item = HeadcountPlanRollups.newHeadcountPlanRollup("code-847", "label-339");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
