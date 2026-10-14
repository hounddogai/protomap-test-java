package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalRatingForecastTest {
    @Test
    void startsInPlanned() {
        GlobalRatingForecast item = GlobalRatingForecasts.newGlobalRatingForecast("code-752", "label-576");
        assertEquals(GlobalRatingForecastStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        GlobalRatingForecast item = GlobalRatingForecasts.newGlobalRatingForecast("code-752", "label-576");
        try {
            item.moveTo(GlobalRatingForecastStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalRatingForecastStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalRatingForecast item = GlobalRatingForecasts.newGlobalRatingForecast("code-752", "label-576");
        item.setStatus(GlobalRatingForecastStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalRatingForecastStatus.PLANNED), "move");
    }
}
