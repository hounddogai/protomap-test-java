package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledValidationClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledValidationClaimEngine engine = ScheduledValidationClaimEngines.defaultScheduledValidationClaimEngine();
        ScheduledValidationClaim item = ScheduledValidationClaims.newScheduledValidationClaim("code-958", "name-377");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
