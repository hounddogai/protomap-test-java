package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AttestationProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationProfileEngine engine = AttestationProfileEngines.defaultAttestationProfileEngine(Flags.newRegistry());
        AttestationProfile item = AttestationProfiles.newAttestationProfile("code-374", "title-490");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
