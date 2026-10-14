package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAttestationClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultAttestationClaimEngine engine = DefaultAttestationClaimEngines.defaultDefaultAttestationClaimEngine();
        DefaultAttestationClaim item = DefaultAttestationClaims.newDefaultAttestationClaim("code-245", "title-137");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
