package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingAccrualClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingAccrualClaimEngine engine = RollingAccrualClaimEngines.defaultRollingAccrualClaimEngine();
        RollingAccrualClaim item = RollingAccrualClaims.newRollingAccrualClaim("code-549", "name-184");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
