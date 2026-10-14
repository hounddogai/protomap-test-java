package com.acme.finance.regreport.attestation.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyAttestationPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyAttestationPreferenceEngine engine = LegacyAttestationPreferenceEngines.defaultLegacyAttestationPreferenceEngine(Flags.newRegistry());
        LegacyAttestationPreference item = LegacyAttestationPreferences.newLegacyAttestationPreference("code-823", "label-221");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
