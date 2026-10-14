package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class HeadcountPlanMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanMappingEngine engine = HeadcountPlanMappingEngines.defaultHeadcountPlanMappingEngine(Flags.newRegistry());
        HeadcountPlanMapping item = HeadcountPlanMappings.newHeadcountPlanMapping("code-719", "name-470");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
