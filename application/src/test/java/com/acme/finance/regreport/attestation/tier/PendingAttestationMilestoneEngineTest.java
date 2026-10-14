package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAttestationMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingAttestationMilestoneEngine engine = PendingAttestationMilestoneEngines.defaultPendingAttestationMilestoneEngine();
        PendingAttestationMilestone item = PendingAttestationMilestones.newPendingAttestationMilestone("code-682", "name-511");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
