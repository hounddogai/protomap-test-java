package com.acme.finance.credit.rating.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingForecastTest {
    @Test
    void startsInRequested() {
        RatingForecast item = RatingForecasts.newRatingForecast("code-535", "label-14");
        assertEquals(RatingForecastStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RatingForecast item = RatingForecasts.newRatingForecast("code-535", "label-14");
        try {
            item.moveTo(RatingForecastStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingForecastStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RatingForecast item = RatingForecasts.newRatingForecast("code-535", "label-14");
        item.setStatus(RatingForecastStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingForecastStatus.REQUESTED), "move");
    }
}
