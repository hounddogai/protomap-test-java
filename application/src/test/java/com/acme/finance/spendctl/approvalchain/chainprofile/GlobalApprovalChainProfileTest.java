package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainProfileTest {
    @Test
    void startsInDraft() {
        GlobalApprovalChainProfile item = GlobalApprovalChainProfiles.newGlobalApprovalChainProfile("code-647", "title-693");
        assertEquals(GlobalApprovalChainProfileStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        GlobalApprovalChainProfile item = GlobalApprovalChainProfiles.newGlobalApprovalChainProfile("code-647", "title-693");
        try {
            item.moveTo(GlobalApprovalChainProfileStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalApprovalChainProfileStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        GlobalApprovalChainProfile item = GlobalApprovalChainProfiles.newGlobalApprovalChainProfile("code-647", "title-693");
        item.setStatus(GlobalApprovalChainProfileStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalApprovalChainProfileStatus.DRAFT), "move");
    }
}
