package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalProposalTest {
    @Test
    void startsInRequested() {
        RenewalProposal item = RenewalProposals.newRenewalProposal("code-320", "label-716");
        assertEquals(RenewalProposalStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RenewalProposal item = RenewalProposals.newRenewalProposal("code-320", "label-716");
        try {
            item.moveTo(RenewalProposalStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalProposalStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RenewalProposal item = RenewalProposals.newRenewalProposal("code-320", "label-716");
        item.setStatus(RenewalProposalStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalProposalStatus.REQUESTED), "move");
    }
}
