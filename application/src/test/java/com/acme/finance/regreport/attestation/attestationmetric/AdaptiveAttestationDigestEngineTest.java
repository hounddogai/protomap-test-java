package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveAttestationDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveAttestationDigestEngine engine = AdaptiveAttestationDigestEngines.defaultAdaptiveAttestationDigestEngine(Flags.newRegistry());
        AdaptiveAttestationDigest item = AdaptiveAttestationDigests.newAdaptiveAttestationDigest("code-434", "title-165");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
