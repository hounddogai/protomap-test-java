package com.acme.finance.fpna.headcountplan.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class HeadcountPlanOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanOverrideEngine engine = HeadcountPlanOverrideEngines.defaultHeadcountPlanOverrideEngine(Flags.newRegistry());
        HeadcountPlanOverride item = HeadcountPlanOverrides.newHeadcountPlanOverride("code-852", "name-277");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
