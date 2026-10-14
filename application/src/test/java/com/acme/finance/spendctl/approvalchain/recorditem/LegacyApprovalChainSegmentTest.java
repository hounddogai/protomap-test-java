package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyApprovalChainSegmentTest {
    @Test
    void startsInPlanned() {
        LegacyApprovalChainSegment item = LegacyApprovalChainSegments.newLegacyApprovalChainSegment("code-704", "label-272");
        assertEquals(LegacyApprovalChainSegmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        LegacyApprovalChainSegment item = LegacyApprovalChainSegments.newLegacyApprovalChainSegment("code-704", "label-272");
        try {
            item.moveTo(LegacyApprovalChainSegmentStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyApprovalChainSegmentStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LegacyApprovalChainSegment item = LegacyApprovalChainSegments.newLegacyApprovalChainSegment("code-704", "label-272");
        item.setStatus(LegacyApprovalChainSegmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyApprovalChainSegmentStatus.PLANNED), "move");
    }
}
