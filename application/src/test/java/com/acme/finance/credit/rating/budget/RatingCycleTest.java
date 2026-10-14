package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingCycleTest {
    @Test
    void startsInDraft() {
        RatingCycle item = RatingCycles.newRatingCycle("code-455", "name-624");
        assertEquals(RatingCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RatingCycle item = RatingCycles.newRatingCycle("code-455", "name-624");
        try {
            item.moveTo(RatingCycleStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingCycleStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RatingCycle item = RatingCycles.newRatingCycle("code-455", "name-624");
        item.setStatus(RatingCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingCycleStatus.DRAFT), "move");
    }
}
