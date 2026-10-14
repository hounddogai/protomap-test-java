package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingSegmentTest {
    @Test
    void startsInCreated() {
        RatingSegment item = RatingSegments.newRatingSegment("code-857", "name-446");
        assertEquals(RatingSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RatingSegment item = RatingSegments.newRatingSegment("code-857", "name-446");
        try {
            item.moveTo(RatingSegmentStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingSegmentStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RatingSegment item = RatingSegments.newRatingSegment("code-857", "name-446");
        item.setStatus(RatingSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingSegmentStatus.CREATED), "move");
    }
}
