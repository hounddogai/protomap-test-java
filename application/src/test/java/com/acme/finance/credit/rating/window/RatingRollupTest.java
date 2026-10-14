package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingRollupTest {
    @Test
    void startsInCreated() {
        RatingRollup item = RatingRollups.newRatingRollup("code-187", "title-497");
        assertEquals(RatingRollupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RatingRollup item = RatingRollups.newRatingRollup("code-187", "title-497");
        try {
            item.moveTo(RatingRollupStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingRollupStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RatingRollup item = RatingRollups.newRatingRollup("code-187", "title-497");
        item.setStatus(RatingRollupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingRollupStatus.CREATED), "move");
    }
}
