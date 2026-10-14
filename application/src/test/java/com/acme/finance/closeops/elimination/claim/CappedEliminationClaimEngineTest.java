package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedEliminationClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedEliminationClaimEngine engine = CappedEliminationClaimEngines.defaultCappedEliminationClaimEngine(Flags.newRegistry());
        CappedEliminationClaim item = CappedEliminationClaims.newCappedEliminationClaim("code-59", "title-993");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
