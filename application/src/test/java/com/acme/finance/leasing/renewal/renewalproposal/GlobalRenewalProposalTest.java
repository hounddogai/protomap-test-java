package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalRenewalProposalTest {
    @Test
    void startsInRequested() {
        GlobalRenewalProposal item = GlobalRenewalProposals.newGlobalRenewalProposal("code-478", "name-602");
        assertEquals(GlobalRenewalProposalStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        GlobalRenewalProposal item = GlobalRenewalProposals.newGlobalRenewalProposal("code-478", "name-602");
        try {
            item.moveTo(GlobalRenewalProposalStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalRenewalProposalStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalRenewalProposal item = GlobalRenewalProposals.newGlobalRenewalProposal("code-478", "name-602");
        item.setStatus(GlobalRenewalProposalStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalRenewalProposalStatus.REQUESTED), "move");
    }
}
