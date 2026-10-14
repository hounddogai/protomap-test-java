package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedRenewalProposalTest {
    @Test
    void startsInCreated() {
        BatchedRenewalProposal item = BatchedRenewalProposals.newBatchedRenewalProposal("code-768", "title-156");
        assertEquals(BatchedRenewalProposalStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        BatchedRenewalProposal item = BatchedRenewalProposals.newBatchedRenewalProposal("code-768", "title-156");
        try {
            item.moveTo(BatchedRenewalProposalStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedRenewalProposalStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedRenewalProposal item = BatchedRenewalProposals.newBatchedRenewalProposal("code-768", "title-156");
        item.setStatus(BatchedRenewalProposalStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedRenewalProposalStatus.CREATED), "move");
    }
}
