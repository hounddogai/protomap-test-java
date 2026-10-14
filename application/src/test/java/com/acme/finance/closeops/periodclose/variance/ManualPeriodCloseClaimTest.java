package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPeriodCloseClaimTest {
    @Test
    void startsInProposed() {
        ManualPeriodCloseClaim item = ManualPeriodCloseClaims.newManualPeriodCloseClaim("code-180", "label-524");
        assertEquals(ManualPeriodCloseClaimStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ManualPeriodCloseClaim item = ManualPeriodCloseClaims.newManualPeriodCloseClaim("code-180", "label-524");
        try {
            item.moveTo(ManualPeriodCloseClaimStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPeriodCloseClaimStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ManualPeriodCloseClaim item = ManualPeriodCloseClaims.newManualPeriodCloseClaim("code-180", "label-524");
        item.setStatus(ManualPeriodCloseClaimStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPeriodCloseClaimStatus.PROPOSED), "move");
    }
}
