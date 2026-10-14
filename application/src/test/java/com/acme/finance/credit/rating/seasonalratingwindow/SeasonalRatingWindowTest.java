package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalRatingWindowTest {
    @Test
    void startsInProposed() {
        SeasonalRatingWindow item = SeasonalRatingWindows.newSeasonalRatingWindow("code-766", "title-89");
        assertEquals(SeasonalRatingWindowStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        SeasonalRatingWindow item = SeasonalRatingWindows.newSeasonalRatingWindow("code-766", "title-89");
        try {
            item.moveTo(SeasonalRatingWindowStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalRatingWindowStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SeasonalRatingWindow item = SeasonalRatingWindows.newSeasonalRatingWindow("code-766", "title-89");
        item.setStatus(SeasonalRatingWindowStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalRatingWindowStatus.PROPOSED), "move");
    }
}
