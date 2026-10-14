package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class HeadcountPlanClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanClaimEngine engine = HeadcountPlanClaimEngines.defaultHeadcountPlanClaimEngine(Flags.newRegistry());
        HeadcountPlanClaim item = HeadcountPlanClaims.newHeadcountPlanClaim("code-330", "label-215");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
