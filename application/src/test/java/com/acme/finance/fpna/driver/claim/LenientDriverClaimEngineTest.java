package com.acme.finance.fpna.driver.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientDriverClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientDriverClaimEngine engine = LenientDriverClaimEngines.defaultLenientDriverClaimEngine();
        LenientDriverClaim item = LenientDriverClaims.newLenientDriverClaim("code-298", "title-893");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
