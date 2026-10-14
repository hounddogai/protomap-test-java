package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictBankStatementClaimTest {
    @Test
    void startsInOpen() {
        StrictBankStatementClaim item = StrictBankStatementClaims.newStrictBankStatementClaim("code-859", "name-148");
        assertEquals(StrictBankStatementClaimStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        StrictBankStatementClaim item = StrictBankStatementClaims.newStrictBankStatementClaim("code-859", "name-148");
        try {
            item.moveTo(StrictBankStatementClaimStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictBankStatementClaimStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StrictBankStatementClaim item = StrictBankStatementClaims.newStrictBankStatementClaim("code-859", "name-148");
        item.setStatus(StrictBankStatementClaimStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictBankStatementClaimStatus.OPEN), "move");
    }
}
