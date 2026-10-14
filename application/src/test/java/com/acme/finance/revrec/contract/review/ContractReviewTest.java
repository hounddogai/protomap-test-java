package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractReviewTest {
    @Test
    void startsInRequested() {
        ContractReview item = ContractReviews.newContractReview("code-802", "name-351");
        assertEquals(ContractReviewStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ContractReview item = ContractReviews.newContractReview("code-802", "name-351");
        try {
            item.moveTo(ContractReviewStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractReviewStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ContractReview item = ContractReviews.newContractReview("code-802", "name-351");
        item.setStatus(ContractReviewStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractReviewStatus.REQUESTED), "move");
    }
}
