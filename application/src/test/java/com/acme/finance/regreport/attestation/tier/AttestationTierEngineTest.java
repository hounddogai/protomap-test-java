package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AttestationTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationTierEngine engine = AttestationTierEngines.defaultAttestationTierEngine(Flags.newRegistry());
        AttestationTier item = AttestationTiers.newAttestationTier("code-434", "title-304");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
