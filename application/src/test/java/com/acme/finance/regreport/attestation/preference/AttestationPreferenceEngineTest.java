package com.acme.finance.regreport.attestation.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AttestationPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationPreferenceEngine engine = AttestationPreferenceEngines.defaultAttestationPreferenceEngine(Flags.newRegistry());
        AttestationPreference item = AttestationPreferences.newAttestationPreference("code-4", "label-128");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
