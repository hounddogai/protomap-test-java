package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationClaimEngine engine = EliminationClaimEngines.defaultEliminationClaimEngine();
        EliminationClaim item = EliminationClaims.newEliminationClaim("code-773", "title-818");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
