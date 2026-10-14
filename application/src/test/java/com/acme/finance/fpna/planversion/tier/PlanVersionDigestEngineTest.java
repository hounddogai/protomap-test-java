package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PlanVersionDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionDigestEngine engine = PlanVersionDigestEngines.defaultPlanVersionDigestEngine(Flags.newRegistry());
        PlanVersionDigest item = PlanVersionDigests.newPlanVersionDigest("code-551", "title-667");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
