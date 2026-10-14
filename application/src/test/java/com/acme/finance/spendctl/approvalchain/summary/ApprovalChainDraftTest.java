package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainDraftTest {
    @Test
    void startsInPlanned() {
        ApprovalChainDraft item = ApprovalChainDrafts.newApprovalChainDraft("code-517", "title-412");
        assertEquals(ApprovalChainDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ApprovalChainDraft item = ApprovalChainDrafts.newApprovalChainDraft("code-517", "title-412");
        try {
            item.moveTo(ApprovalChainDraftStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainDraftStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ApprovalChainDraft item = ApprovalChainDrafts.newApprovalChainDraft("code-517", "title-412");
        item.setStatus(ApprovalChainDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainDraftStatus.PLANNED), "move");
    }
}
