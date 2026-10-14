package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationProposalTest {
    @Test
    void startsInCreated() {
        AttestationProposal item = AttestationProposals.newAttestationProposal("code-148", "label-739");
        assertEquals(AttestationProposalStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AttestationProposal item = AttestationProposals.newAttestationProposal("code-148", "label-739");
        try {
            item.moveTo(AttestationProposalStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationProposalStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AttestationProposal item = AttestationProposals.newAttestationProposal("code-148", "label-739");
        item.setStatus(AttestationProposalStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationProposalStatus.CREATED), "move");
    }
}
