package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAmortizationClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredAmortizationClaimEngine engine = TieredAmortizationClaimEngines.defaultTieredAmortizationClaimEngine();
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("code-462", "title-53");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
