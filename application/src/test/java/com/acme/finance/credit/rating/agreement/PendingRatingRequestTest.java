package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRatingRequestTest {
    @Test
    void startsInProposed() {
        PendingRatingRequest item = PendingRatingRequests.newPendingRatingRequest("code-525", "name-358");
        assertEquals(PendingRatingRequestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PendingRatingRequest item = PendingRatingRequests.newPendingRatingRequest("code-525", "name-358");
        try {
            item.moveTo(PendingRatingRequestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingRatingRequestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingRatingRequest item = PendingRatingRequests.newPendingRatingRequest("code-525", "name-358");
        item.setStatus(PendingRatingRequestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingRatingRequestStatus.PROPOSED), "move");
    }
}
