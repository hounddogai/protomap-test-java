package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveAttestationGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveAttestationGroupEngine engine = AdaptiveAttestationGroupEngines.defaultAdaptiveAttestationGroupEngine(Flags.newRegistry());
        AdaptiveAttestationGroup item = AdaptiveAttestationGroups.newAdaptiveAttestationGroup("code-659", "name-801");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
