package com.acme.finance.spendctl.approvalchain.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainBundleTest {
    @Test
    void startsInOpen() {
        ApprovalChainBundle item = ApprovalChainBundles.newApprovalChainBundle("code-843", "label-243");
        assertEquals(ApprovalChainBundleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ApprovalChainBundle item = ApprovalChainBundles.newApprovalChainBundle("code-843", "label-243");
        try {
            item.moveTo(ApprovalChainBundleStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainBundleStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ApprovalChainBundle item = ApprovalChainBundles.newApprovalChainBundle("code-843", "label-243");
        item.setStatus(ApprovalChainBundleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainBundleStatus.OPEN), "move");
    }
}
