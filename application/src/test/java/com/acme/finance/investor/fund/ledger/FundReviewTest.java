package com.acme.finance.investor.fund.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundReviewTest {
    @Test
    void startsInDraft() {
        FundReview item = FundReviews.newFundReview("code-556", "name-29");
        assertEquals(FundReviewStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        FundReview item = FundReviews.newFundReview("code-556", "name-29");
        try {
            item.moveTo(FundReviewStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundReviewStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FundReview item = FundReviews.newFundReview("code-556", "name-29");
        item.setStatus(FundReviewStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundReviewStatus.DRAFT), "move");
    }
}
