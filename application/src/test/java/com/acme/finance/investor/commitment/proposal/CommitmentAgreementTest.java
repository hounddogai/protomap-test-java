package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentAgreementTest {
    @Test
    void startsInIdle() {
        CommitmentAgreement item = CommitmentAgreements.newCommitmentAgreement("code-277", "label-200");
        assertEquals(CommitmentAgreementStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        CommitmentAgreement item = CommitmentAgreements.newCommitmentAgreement("code-277", "label-200");
        try {
            item.moveTo(CommitmentAgreementStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentAgreementStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CommitmentAgreement item = CommitmentAgreements.newCommitmentAgreement("code-277", "label-200");
        item.setStatus(CommitmentAgreementStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentAgreementStatus.IDLE), "move");
    }
}
