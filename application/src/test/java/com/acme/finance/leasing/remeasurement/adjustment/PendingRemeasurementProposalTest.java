package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRemeasurementProposalTest {
    @Test
    void startsInProposed() {
        PendingRemeasurementProposal item = PendingRemeasurementProposals.newPendingRemeasurementProposal("code-119", "title-244");
        assertEquals(PendingRemeasurementProposalStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PendingRemeasurementProposal item = PendingRemeasurementProposals.newPendingRemeasurementProposal("code-119", "title-244");
        try {
            item.moveTo(PendingRemeasurementProposalStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingRemeasurementProposalStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingRemeasurementProposal item = PendingRemeasurementProposals.newPendingRemeasurementProposal("code-119", "title-244");
        item.setStatus(PendingRemeasurementProposalStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingRemeasurementProposalStatus.PROPOSED), "move");
    }
}
