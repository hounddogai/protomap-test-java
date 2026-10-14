package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentQuotaTest {
    @Test
    void startsInRequested() {
        CommitmentQuota item = CommitmentQuotas.newCommitmentQuota("code-162", "label-322");
        assertEquals(CommitmentQuotaStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        CommitmentQuota item = CommitmentQuotas.newCommitmentQuota("code-162", "label-322");
        try {
            item.moveTo(CommitmentQuotaStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentQuotaStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CommitmentQuota item = CommitmentQuotas.newCommitmentQuota("code-162", "label-322");
        item.setStatus(CommitmentQuotaStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentQuotaStatus.REQUESTED), "move");
    }
}
