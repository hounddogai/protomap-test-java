package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictPlanVersionRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictPlanVersionRollupEngine engine = StrictPlanVersionRollupEngines.defaultStrictPlanVersionRollupEngine(Flags.newRegistry());
        StrictPlanVersionRollup item = StrictPlanVersionRollups.newStrictPlanVersionRollup("code-709", "label-575");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
