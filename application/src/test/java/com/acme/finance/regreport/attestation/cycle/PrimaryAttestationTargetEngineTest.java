package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAttestationTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryAttestationTargetEngine engine = PrimaryAttestationTargetEngines.defaultPrimaryAttestationTargetEngine();
        PrimaryAttestationTarget item = PrimaryAttestationTargets.newPrimaryAttestationTarget("code-587", "label-617");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
