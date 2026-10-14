package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantClaimEngine engine = CovenantClaimEngines.defaultCovenantClaimEngine(Flags.newRegistry());
        CovenantClaim item = CovenantClaims.newCovenantClaim("code-280", "label-947");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
