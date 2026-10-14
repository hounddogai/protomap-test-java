package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingCycleTest {
    @Test
    void startsInDraft() {
        AdaptiveRatingCycle item = AdaptiveRatingCycles.newAdaptiveRatingCycle("code-553", "title-551");
        assertEquals(AdaptiveRatingCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        AdaptiveRatingCycle item = AdaptiveRatingCycles.newAdaptiveRatingCycle("code-553", "title-551");
        try {
            item.moveTo(AdaptiveRatingCycleStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveRatingCycleStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AdaptiveRatingCycle item = AdaptiveRatingCycles.newAdaptiveRatingCycle("code-553", "title-551");
        item.setStatus(AdaptiveRatingCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveRatingCycleStatus.DRAFT), "move");
    }
}
