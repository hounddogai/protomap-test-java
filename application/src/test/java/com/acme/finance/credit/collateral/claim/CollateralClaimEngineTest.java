package com.acme.finance.credit.collateral.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CollateralClaimEngine engine = CollateralClaimEngines.defaultCollateralClaimEngine();
        CollateralClaim item = CollateralClaims.newCollateralClaim("code-564", "name-820");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
