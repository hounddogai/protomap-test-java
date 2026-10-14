package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationDraftEngine engine = AttestationDraftEngines.defaultAttestationDraftEngine();
        AttestationDraft item = AttestationDrafts.newAttestationDraft("code-563", "name-58");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
