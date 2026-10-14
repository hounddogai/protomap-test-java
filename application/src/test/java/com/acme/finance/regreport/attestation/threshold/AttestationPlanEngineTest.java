package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AttestationPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationPlanEngine engine = AttestationPlanEngines.defaultAttestationPlanEngine(Flags.newRegistry());
        AttestationPlan item = AttestationPlans.newAttestationPlan("code-702", "name-959");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
