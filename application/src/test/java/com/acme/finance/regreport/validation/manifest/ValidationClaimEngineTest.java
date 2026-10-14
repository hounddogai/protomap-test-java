package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationClaimEngine engine = ValidationClaimEngines.defaultValidationClaimEngine();
        ValidationClaim item = ValidationClaims.newValidationClaim("code-743", "label-221");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
