package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementReviewTest {
    @Test
    void startsInProposed() {
        BankStatementReview item = BankStatementReviews.newBankStatementReview("code-800", "title-308");
        assertEquals(BankStatementReviewStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BankStatementReview item = BankStatementReviews.newBankStatementReview("code-800", "title-308");
        try {
            item.moveTo(BankStatementReviewStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementReviewStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BankStatementReview item = BankStatementReviews.newBankStatementReview("code-800", "title-308");
        item.setStatus(BankStatementReviewStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementReviewStatus.PROPOSED), "move");
    }
}
