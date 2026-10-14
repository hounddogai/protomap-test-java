package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledPlanVersionRequestEngine engine = ScheduledPlanVersionRequestEngines.defaultScheduledPlanVersionRequestEngine(Flags.newRegistry());
        ScheduledPlanVersionRequest item = ScheduledPlanVersionRequests.newScheduledPlanVersionRequest("code-614", "title-679");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
