package com.acme.finance.regreport.attestation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationPolicyEngine engine = AttestationPolicyEngines.defaultAttestationPolicyEngine();
        AttestationPolicy item = AttestationPolicies.newAttestationPolicy("code-516", "name-392");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
