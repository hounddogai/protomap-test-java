package com.acme.finance.credit.rating.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRatingForecastTest {
    @Test
    void startsInProposed() {
        LenientRatingForecast item = LenientRatingForecasts.newLenientRatingForecast("code-623", "title-639");
        assertEquals(LenientRatingForecastStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LenientRatingForecast item = LenientRatingForecasts.newLenientRatingForecast("code-623", "title-639");
        try {
            item.moveTo(LenientRatingForecastStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientRatingForecastStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LenientRatingForecast item = LenientRatingForecasts.newLenientRatingForecast("code-623", "title-639");
        item.setStatus(LenientRatingForecastStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientRatingForecastStatus.PROPOSED), "move");
    }
}
