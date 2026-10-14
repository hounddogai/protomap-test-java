package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultApprovalChainProfileTest {
    @Test
    void startsInCreated() {
        DefaultApprovalChainProfile item = DefaultApprovalChainProfiles.newDefaultApprovalChainProfile("code-79", "label-759");
        assertEquals(DefaultApprovalChainProfileStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        DefaultApprovalChainProfile item = DefaultApprovalChainProfiles.newDefaultApprovalChainProfile("code-79", "label-759");
        try {
            item.moveTo(DefaultApprovalChainProfileStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultApprovalChainProfileStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultApprovalChainProfile item = DefaultApprovalChainProfiles.newDefaultApprovalChainProfile("code-79", "label-759");
        item.setStatus(DefaultApprovalChainProfileStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultApprovalChainProfileStatus.CREATED), "move");
    }
}
