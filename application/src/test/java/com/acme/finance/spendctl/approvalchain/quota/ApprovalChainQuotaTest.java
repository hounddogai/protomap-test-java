package com.acme.finance.spendctl.approvalchain.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainQuotaTest {
    @Test
    void startsInNew() {
        ApprovalChainQuota item = ApprovalChainQuotas.newApprovalChainQuota("code-343", "title-571");
        assertEquals(ApprovalChainQuotaStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ApprovalChainQuota item = ApprovalChainQuotas.newApprovalChainQuota("code-343", "title-571");
        try {
            item.moveTo(ApprovalChainQuotaStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainQuotaStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ApprovalChainQuota item = ApprovalChainQuotas.newApprovalChainQuota("code-343", "title-571");
        item.setStatus(ApprovalChainQuotaStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainQuotaStatus.NEW), "move");
    }
}
