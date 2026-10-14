package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainNoticeTest {
    @Test
    void startsInRequested() {
        GlobalApprovalChainNotice item = GlobalApprovalChainNotices.newGlobalApprovalChainNotice("code-219", "title-92");
        assertEquals(GlobalApprovalChainNoticeStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        GlobalApprovalChainNotice item = GlobalApprovalChainNotices.newGlobalApprovalChainNotice("code-219", "title-92");
        try {
            item.moveTo(GlobalApprovalChainNoticeStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalApprovalChainNoticeStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalApprovalChainNotice item = GlobalApprovalChainNotices.newGlobalApprovalChainNotice("code-219", "title-92");
        item.setStatus(GlobalApprovalChainNoticeStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalApprovalChainNoticeStatus.REQUESTED), "move");
    }
}
