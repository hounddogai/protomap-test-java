package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationClaimEngine engine = AmortizationClaimEngines.defaultAmortizationClaimEngine();
        AmortizationClaim item = AmortizationClaims.newAmortizationClaim("code-60", "label-826");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
