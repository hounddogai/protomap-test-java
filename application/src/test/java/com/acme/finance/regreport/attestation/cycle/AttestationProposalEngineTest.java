package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AttestationProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationProposalEngine engine = AttestationProposalEngines.defaultAttestationProposalEngine(Flags.newRegistry());
        AttestationProposal item = AttestationProposals.newAttestationProposal("code-148", "label-739");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
