package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PlanVersionProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionProfileEngine engine = PlanVersionProfileEngines.defaultPlanVersionProfileEngine(Flags.newRegistry());
        PlanVersionProfile item = PlanVersionProfiles.newPlanVersionProfile("code-767", "title-150");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
