package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AttestationRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationRequestEngine engine = AttestationRequestEngines.defaultAttestationRequestEngine(Flags.newRegistry());
        AttestationRequest item = AttestationRequests.newAttestationRequest("code-320", "title-861");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
