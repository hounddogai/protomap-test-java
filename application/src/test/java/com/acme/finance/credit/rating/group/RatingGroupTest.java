package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingGroupTest {
    @Test
    void startsInCreated() {
        RatingGroup item = RatingGroups.newRatingGroup("code-29", "title-713");
        assertEquals(RatingGroupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RatingGroup item = RatingGroups.newRatingGroup("code-29", "title-713");
        try {
            item.moveTo(RatingGroupStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingGroupStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RatingGroup item = RatingGroups.newRatingGroup("code-29", "title-713");
        item.setStatus(RatingGroupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingGroupStatus.CREATED), "move");
    }
}
