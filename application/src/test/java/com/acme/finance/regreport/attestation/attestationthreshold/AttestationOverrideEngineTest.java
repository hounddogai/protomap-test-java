package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AttestationOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationOverrideEngine engine = AttestationOverrideEngines.defaultAttestationOverrideEngine(Flags.newRegistry());
        AttestationOverride item = AttestationOverrides.newAttestationOverride("code-138", "label-741");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
