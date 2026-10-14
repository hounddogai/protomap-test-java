package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingSpendLimitReviewTest {
    @Test
    void startsInPlanned() {
        RollingSpendLimitReview item = RollingSpendLimitReviews.newRollingSpendLimitReview("code-654", "label-514");
        assertEquals(RollingSpendLimitReviewStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        RollingSpendLimitReview item = RollingSpendLimitReviews.newRollingSpendLimitReview("code-654", "label-514");
        try {
            item.moveTo(RollingSpendLimitReviewStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingSpendLimitReviewStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RollingSpendLimitReview item = RollingSpendLimitReviews.newRollingSpendLimitReview("code-654", "label-514");
        item.setStatus(RollingSpendLimitReviewStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingSpendLimitReviewStatus.PLANNED), "move");
    }
}
