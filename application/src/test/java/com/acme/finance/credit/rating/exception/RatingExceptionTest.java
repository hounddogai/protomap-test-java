package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingExceptionTest {
    @Test
    void startsInOpen() {
        RatingException item = RatingExceptions.newRatingException("code-366", "name-262");
        assertEquals(RatingExceptionStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        RatingException item = RatingExceptions.newRatingException("code-366", "name-262");
        try {
            item.moveTo(RatingExceptionStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingExceptionStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RatingException item = RatingExceptions.newRatingException("code-366", "name-262");
        item.setStatus(RatingExceptionStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingExceptionStatus.OPEN), "move");
    }
}
