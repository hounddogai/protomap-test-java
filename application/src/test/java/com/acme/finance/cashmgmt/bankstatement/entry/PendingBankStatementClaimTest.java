package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingBankStatementClaimTest {
    @Test
    void startsInIdle() {
        PendingBankStatementClaim item = PendingBankStatementClaims.newPendingBankStatementClaim("code-47", "label-500");
        assertEquals(PendingBankStatementClaimStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PendingBankStatementClaim item = PendingBankStatementClaims.newPendingBankStatementClaim("code-47", "label-500");
        try {
            item.moveTo(PendingBankStatementClaimStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingBankStatementClaimStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PendingBankStatementClaim item = PendingBankStatementClaims.newPendingBankStatementClaim("code-47", "label-500");
        item.setStatus(PendingBankStatementClaimStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingBankStatementClaimStatus.IDLE), "move");
    }
}
