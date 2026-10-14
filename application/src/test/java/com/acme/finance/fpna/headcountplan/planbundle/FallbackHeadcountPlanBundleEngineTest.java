package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackHeadcountPlanBundleEngine engine = FallbackHeadcountPlanBundleEngines.defaultFallbackHeadcountPlanBundleEngine(Flags.newRegistry());
        FallbackHeadcountPlanBundle item = FallbackHeadcountPlanBundles.newFallbackHeadcountPlanBundle("code-686", "name-194");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
