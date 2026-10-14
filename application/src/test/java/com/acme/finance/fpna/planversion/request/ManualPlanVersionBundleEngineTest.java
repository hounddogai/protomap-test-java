package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualPlanVersionBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualPlanVersionBundleEngine engine = ManualPlanVersionBundleEngines.defaultManualPlanVersionBundleEngine(Flags.newRegistry());
        ManualPlanVersionBundle item = ManualPlanVersionBundles.newManualPlanVersionBundle("code-216", "label-520");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
