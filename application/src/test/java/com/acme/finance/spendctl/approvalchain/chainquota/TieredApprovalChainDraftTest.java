package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredApprovalChainDraftTest {
    @Test
    void startsInCreated() {
        TieredApprovalChainDraft item = TieredApprovalChainDrafts.newTieredApprovalChainDraft("code-854", "label-964");
        assertEquals(TieredApprovalChainDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        TieredApprovalChainDraft item = TieredApprovalChainDrafts.newTieredApprovalChainDraft("code-854", "label-964");
        try {
            item.moveTo(TieredApprovalChainDraftStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredApprovalChainDraftStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TieredApprovalChainDraft item = TieredApprovalChainDrafts.newTieredApprovalChainDraft("code-854", "label-964");
        item.setStatus(TieredApprovalChainDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredApprovalChainDraftStatus.CREATED), "move");
    }
}
