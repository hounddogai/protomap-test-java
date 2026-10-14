package com.acme.finance.investor.nav.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavClaimEngine engine = NavClaimEngines.defaultNavClaimEngine();
        NavClaim item = NavClaims.newNavClaim("code-895", "name-390");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
