package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachReviewTest {
    @Test
    void startsInNew() {
        PolicyBreachReview item = PolicyBreachReviews.newPolicyBreachReview("code-601", "label-786");
        assertEquals(PolicyBreachReviewStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        PolicyBreachReview item = PolicyBreachReviews.newPolicyBreachReview("code-601", "label-786");
        try {
            item.moveTo(PolicyBreachReviewStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachReviewStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PolicyBreachReview item = PolicyBreachReviews.newPolicyBreachReview("code-601", "label-786");
        item.setStatus(PolicyBreachReviewStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachReviewStatus.NEW), "move");
    }
}
