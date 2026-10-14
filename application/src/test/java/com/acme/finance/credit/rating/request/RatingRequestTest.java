package com.acme.finance.credit.rating.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingRequestTest {
    @Test
    void startsInCreated() {
        RatingRequest item = RatingRequests.newRatingRequest("code-153", "label-789");
        assertEquals(RatingRequestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RatingRequest item = RatingRequests.newRatingRequest("code-153", "label-789");
        try {
            item.moveTo(RatingRequestStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingRequestStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RatingRequest item = RatingRequests.newRatingRequest("code-153", "label-789");
        item.setStatus(RatingRequestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingRequestStatus.CREATED), "move");
    }
}
