package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementEstimateTest {
    @Test
    void startsInNew() {
        BankStatementEstimate item = BankStatementEstimates.newBankStatementEstimate("code-56", "label-930");
        assertEquals(BankStatementEstimateStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        BankStatementEstimate item = BankStatementEstimates.newBankStatementEstimate("code-56", "label-930");
        try {
            item.moveTo(BankStatementEstimateStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementEstimateStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BankStatementEstimate item = BankStatementEstimates.newBankStatementEstimate("code-56", "label-930");
        item.setStatus(BankStatementEstimateStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementEstimateStatus.NEW), "move");
    }
}
