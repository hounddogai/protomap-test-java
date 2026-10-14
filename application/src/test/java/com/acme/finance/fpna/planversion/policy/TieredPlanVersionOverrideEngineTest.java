package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredPlanVersionOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredPlanVersionOverrideEngine engine = TieredPlanVersionOverrideEngines.defaultTieredPlanVersionOverrideEngine(Flags.newRegistry());
        TieredPlanVersionOverride item = TieredPlanVersionOverrides.newTieredPlanVersionOverride("code-246", "title-301");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
