package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationProposalTest {
    @Test
    void startsInRequested() {
        ValidationProposal item = ValidationProposals.newValidationProposal("code-564", "label-903");
        assertEquals(ValidationProposalStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ValidationProposal item = ValidationProposals.newValidationProposal("code-564", "label-903");
        try {
            item.moveTo(ValidationProposalStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationProposalStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ValidationProposal item = ValidationProposals.newValidationProposal("code-564", "label-903");
        item.setStatus(ValidationProposalStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationProposalStatus.REQUESTED), "move");
    }
}
