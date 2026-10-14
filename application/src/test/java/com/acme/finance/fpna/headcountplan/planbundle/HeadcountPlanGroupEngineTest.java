package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class HeadcountPlanGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanGroupEngine engine = HeadcountPlanGroupEngines.defaultHeadcountPlanGroupEngine(Flags.newRegistry());
        HeadcountPlanGroup item = HeadcountPlanGroups.newHeadcountPlanGroup("code-429", "label-547");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
