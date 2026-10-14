package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredApprovalChainEstimateTest {
    @Test
    void startsInOpen() {
        TieredApprovalChainEstimate item = TieredApprovalChainEstimates.newTieredApprovalChainEstimate("code-820", "title-865");
        assertEquals(TieredApprovalChainEstimateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        TieredApprovalChainEstimate item = TieredApprovalChainEstimates.newTieredApprovalChainEstimate("code-820", "title-865");
        try {
            item.moveTo(TieredApprovalChainEstimateStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredApprovalChainEstimateStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TieredApprovalChainEstimate item = TieredApprovalChainEstimates.newTieredApprovalChainEstimate("code-820", "title-865");
        item.setStatus(TieredApprovalChainEstimateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredApprovalChainEstimateStatus.OPEN), "move");
    }
}
