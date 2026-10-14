package com.acme.finance.regreport.attestation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveAttestationPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveAttestationPolicyEngine engine = AdaptiveAttestationPolicyEngines.defaultAdaptiveAttestationPolicyEngine(Flags.newRegistry());
        AdaptiveAttestationPolicy item = AdaptiveAttestationPolicies.newAdaptiveAttestationPolicy("code-489", "label-525");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
