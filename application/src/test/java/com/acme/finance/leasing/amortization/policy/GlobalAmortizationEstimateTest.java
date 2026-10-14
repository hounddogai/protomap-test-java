package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAmortizationEstimateTest {
    @Test
    void startsInProposed() {
        GlobalAmortizationEstimate item = GlobalAmortizationEstimates.newGlobalAmortizationEstimate("code-274", "label-214");
        assertEquals(GlobalAmortizationEstimateStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        GlobalAmortizationEstimate item = GlobalAmortizationEstimates.newGlobalAmortizationEstimate("code-274", "label-214");
        try {
            item.moveTo(GlobalAmortizationEstimateStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalAmortizationEstimateStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalAmortizationEstimate item = GlobalAmortizationEstimates.newGlobalAmortizationEstimate("code-274", "label-214");
        item.setStatus(GlobalAmortizationEstimateStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalAmortizationEstimateStatus.PROPOSED), "move");
    }
}
