package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainSummaryTest {
    @Test
    void startsInIdle() {
        ApprovalChainSummary item = ApprovalChainSummaries.newApprovalChainSummary("code-61", "label-444");
        assertEquals(ApprovalChainSummaryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ApprovalChainSummary item = ApprovalChainSummaries.newApprovalChainSummary("code-61", "label-444");
        try {
            item.moveTo(ApprovalChainSummaryStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainSummaryStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ApprovalChainSummary item = ApprovalChainSummaries.newApprovalChainSummary("code-61", "label-444");
        item.setStatus(ApprovalChainSummaryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainSummaryStatus.IDLE), "move");
    }
}
