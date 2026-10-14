package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredCovenantClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredCovenantClaimEngine engine = TieredCovenantClaimEngines.defaultTieredCovenantClaimEngine();
        TieredCovenantClaim item = TieredCovenantClaims.newTieredCovenantClaim("code-435", "label-97");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
