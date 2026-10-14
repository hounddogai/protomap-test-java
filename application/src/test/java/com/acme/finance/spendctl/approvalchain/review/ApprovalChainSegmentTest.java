package com.acme.finance.spendctl.approvalchain.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainSegmentTest {
    @Test
    void startsInPlanned() {
        ApprovalChainSegment item = ApprovalChainSegments.newApprovalChainSegment("code-181", "label-58");
        assertEquals(ApprovalChainSegmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ApprovalChainSegment item = ApprovalChainSegments.newApprovalChainSegment("code-181", "label-58");
        try {
            item.moveTo(ApprovalChainSegmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainSegmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ApprovalChainSegment item = ApprovalChainSegments.newApprovalChainSegment("code-181", "label-58");
        item.setStatus(ApprovalChainSegmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainSegmentStatus.PLANNED), "move");
    }
}
