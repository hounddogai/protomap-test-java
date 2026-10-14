package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingMappingTest {
    @Test
    void startsInDraft() {
        RatingMapping item = RatingMappings.newRatingMapping("code-225", "title-122");
        assertEquals(RatingMappingStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RatingMapping item = RatingMappings.newRatingMapping("code-225", "title-122");
        try {
            item.moveTo(RatingMappingStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingMappingStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RatingMapping item = RatingMappings.newRatingMapping("code-225", "title-122");
        item.setStatus(RatingMappingStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingMappingStatus.DRAFT), "move");
    }
}
