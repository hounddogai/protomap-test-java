package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingBankStatementEstimateTest {
    @Test
    void startsInRequested() {
        PendingBankStatementEstimate item = PendingBankStatementEstimates.newPendingBankStatementEstimate("code-302", "name-795");
        assertEquals(PendingBankStatementEstimateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PendingBankStatementEstimate item = PendingBankStatementEstimates.newPendingBankStatementEstimate("code-302", "name-795");
        try {
            item.moveTo(PendingBankStatementEstimateStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingBankStatementEstimateStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingBankStatementEstimate item = PendingBankStatementEstimates.newPendingBankStatementEstimate("code-302", "name-795");
        item.setStatus(PendingBankStatementEstimateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingBankStatementEstimateStatus.REQUESTED), "move");
    }
}
