package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementClaimTest {
    @Test
    void startsInDraft() {
        BankStatementClaim item = BankStatementClaims.newBankStatementClaim("code-380", "name-542");
        assertEquals(BankStatementClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        BankStatementClaim item = BankStatementClaims.newBankStatementClaim("code-380", "name-542");
        try {
            item.moveTo(BankStatementClaimStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementClaimStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BankStatementClaim item = BankStatementClaims.newBankStatementClaim("code-380", "name-542");
        item.setStatus(BankStatementClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementClaimStatus.DRAFT), "move");
    }
}
