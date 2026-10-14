package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverReviewTest {
    @Test
    void startsInIdle() {
        DriverReview item = DriverReviews.newDriverReview("code-476", "name-419");
        assertEquals(DriverReviewStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        DriverReview item = DriverReviews.newDriverReview("code-476", "name-419");
        try {
            item.moveTo(DriverReviewStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverReviewStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DriverReview item = DriverReviews.newDriverReview("code-476", "name-419");
        item.setStatus(DriverReviewStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverReviewStatus.IDLE), "move");
    }
}
