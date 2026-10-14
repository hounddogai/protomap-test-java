package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainNoticeTest {
    @Test
    void startsInDraft() {
        ApprovalChainNotice item = ApprovalChainNotices.newApprovalChainNotice("code-121", "name-146");
        assertEquals(ApprovalChainNoticeStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ApprovalChainNotice item = ApprovalChainNotices.newApprovalChainNotice("code-121", "name-146");
        try {
            item.moveTo(ApprovalChainNoticeStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainNoticeStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ApprovalChainNotice item = ApprovalChainNotices.newApprovalChainNotice("code-121", "name-146");
        item.setStatus(ApprovalChainNoticeStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainNoticeStatus.DRAFT), "move");
    }
}
