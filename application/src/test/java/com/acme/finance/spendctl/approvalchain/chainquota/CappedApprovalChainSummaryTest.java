package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedApprovalChainSummaryTest {
    @Test
    void startsInPlanned() {
        CappedApprovalChainSummary item = CappedApprovalChainSummaries.newCappedApprovalChainSummary("code-174", "title-786");
        assertEquals(CappedApprovalChainSummaryStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        CappedApprovalChainSummary item = CappedApprovalChainSummaries.newCappedApprovalChainSummary("code-174", "title-786");
        try {
            item.moveTo(CappedApprovalChainSummaryStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedApprovalChainSummaryStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CappedApprovalChainSummary item = CappedApprovalChainSummaries.newCappedApprovalChainSummary("code-174", "title-786");
        item.setStatus(CappedApprovalChainSummaryStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedApprovalChainSummaryStatus.PLANNED), "move");
    }
}
