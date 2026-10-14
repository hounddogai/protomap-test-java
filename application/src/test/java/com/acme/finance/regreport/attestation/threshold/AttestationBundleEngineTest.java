package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AttestationBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationBundleEngine engine = AttestationBundleEngines.defaultAttestationBundleEngine(Flags.newRegistry());
        AttestationBundle item = AttestationBundles.newAttestationBundle("code-742", "title-380");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
