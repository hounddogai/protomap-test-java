package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainRequestTest {
    @Test
    void startsInPlanned() {
        ApprovalChainRequest item = ApprovalChainRequests.newApprovalChainRequest("code-979", "title-920");
        assertEquals(ApprovalChainRequestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ApprovalChainRequest item = ApprovalChainRequests.newApprovalChainRequest("code-979", "title-920");
        try {
            item.moveTo(ApprovalChainRequestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainRequestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ApprovalChainRequest item = ApprovalChainRequests.newApprovalChainRequest("code-979", "title-920");
        item.setStatus(ApprovalChainRequestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainRequestStatus.PLANNED), "move");
    }
}
