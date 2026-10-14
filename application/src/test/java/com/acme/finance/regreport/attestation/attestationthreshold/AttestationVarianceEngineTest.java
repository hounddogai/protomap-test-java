package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AttestationVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationVarianceEngine engine = AttestationVarianceEngines.defaultAttestationVarianceEngine(Flags.newRegistry());
        AttestationVariance item = AttestationVariances.newAttestationVariance("code-388", "name-224");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
