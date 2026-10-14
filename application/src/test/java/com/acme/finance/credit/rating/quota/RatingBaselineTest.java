package com.acme.finance.credit.rating.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingBaselineTest {
    @Test
    void startsInProposed() {
        RatingBaseline item = RatingBaselines.newRatingBaseline("code-391", "name-226");
        assertEquals(RatingBaselineStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RatingBaseline item = RatingBaselines.newRatingBaseline("code-391", "name-226");
        try {
            item.moveTo(RatingBaselineStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingBaselineStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RatingBaseline item = RatingBaselines.newRatingBaseline("code-391", "name-226");
        item.setStatus(RatingBaselineStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingBaselineStatus.PROPOSED), "move");
    }
}
