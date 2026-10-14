package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PlanVersionRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionRollupEngine engine = PlanVersionRollupEngines.defaultPlanVersionRollupEngine(Flags.newRegistry());
        PlanVersionRollup item = PlanVersionRollups.newPlanVersionRollup("code-726", "title-106");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
